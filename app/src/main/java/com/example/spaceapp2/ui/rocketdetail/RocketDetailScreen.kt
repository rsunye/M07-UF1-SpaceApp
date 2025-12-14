package com.example.spaceapp2.ui.rocketdetail

import Rocket
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import com.example.spaceapp2.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RocketDetailScreen(
    onBack: () -> Unit, viewModel: RocketDetailViewModel = viewModel()
) {
    val context = LocalContext.current
    val rocket by viewModel.rocket.collectAsState()
    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
    val isError by viewModel.error.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            Row (modifier = Modifier.background(MaterialTheme.colorScheme.primaryContainer)) {
                TopAppBar(
                    title = { Text("Detalle del Cohete") }, colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer, titleContentColor = MaterialTheme.colorScheme.primary
                    ), navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack, contentDescription = "Volver"
                            )
                        }
                    })
            }
        }) { paddingValues ->
        when {
            isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CircularProgressIndicator()
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Cargando cohete...")
                    }
                }
            }

            isError -> {
                RocketError(onBack = onBack, viewModel = viewModel)
            }

            else -> {
                rocket?.let {
                    RocketContent(it, context, paddingValues)
                }

            }

        }
    }

}


@Composable
fun DataCard(
    title: String, value: String, modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier, colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center
            )
            Text(
                text = value, fontSize = 16.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun RocketContent(rocket: Rocket, context: Context, paddingValues: PaddingValues) {
    Column(
        modifier = Modifier.fillMaxSize().padding(paddingValues).verticalScroll(rememberScrollState())
    ) {
        Box(
            modifier = Modifier.fillMaxWidth().height(250.dp).background(MaterialTheme.colorScheme.surfaceVariant)
        ) {
            val imageUrl = rocket.image?.first()
            if (imageUrl != null) {
                Image(
                    painter = rememberAsyncImagePainter(model = imageUrl),
                    contentDescription = "“Fotografía del cohete ${rocket.rocketName}",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            } else {
                Box(
                    modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_placeholder),
                            contentDescription = "Sin imagen",
                            modifier = Modifier.size(64.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Sin imagen disponible")
                    }
                }
            }
        }

            Column(
                modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Nombre del cohete
                Text(
                    text = rocket.rocketName ?: "", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary
                )

                // Estado
                Card(
                    modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(
                        containerColor = if (rocket.active) {
                            MaterialTheme.colorScheme.primaryContainer
                        } else {
                            MaterialTheme.colorScheme.errorContainer
                        }
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier.size(12.dp).clip(RoundedCornerShape(6.dp)).background(
                                if (rocket.active) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.error
                                }
                            )
                        )
                        Spacer(modifier = Modifier.size(12.dp))
                        Text(
                            text = if (rocket.active) "🟢 ACTIVO" else "🔴 INACTIVO", fontSize = 16.sp, fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Descripción
                if (!rocket.description.isNullOrEmpty()) {
                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = "Descripción", fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 8.dp)
                            )
                            Text(
                                text = rocket.description, fontSize = 14.sp, lineHeight = 20.sp
                            )
                        }
                    }
                }

                // Datos del cohete
                Text(
                    text = "Especificaciones Técnicas", fontSize = 20.sp, fontWeight = FontWeight.Bold
                )

                // Fila 1
                Row(
                    modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    DataCard(
                        title = "País", value = rocket.country ?: "No disponible", modifier = Modifier.weight(1f)
                    )

                    DataCard(
                        title = "Primer lanzamiento", value = rocket.firstFlight ?: "No disponible", modifier = Modifier.weight(1f)
                    )
                }

                // Fila 2
                Row(
                    modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    DataCard(
                        title = "Éxito",
                        value = if (rocket.successRatePct != null) "${rocket.successRatePct}%" else "No disponible",
                        modifier = Modifier.weight(1f)
                    )
                }

                // Fila 3
                Row(
                    modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    DataCard(
                        title = "Etapas", value = rocket.stages?.toString() ?: stringResource(R.string.not_available), modifier = Modifier.weight(1f)
                    )

                    DataCard(
                        title = "Boosters", value = rocket.boosters?.toString() ?: stringResource(R.string.not_available), modifier = Modifier.weight(1f)
                    )
                }

                // Botón de Wikipedia
                if (!rocket.wikipedia.isNullOrEmpty()) {
                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = {
                            openWikipedia(context, rocket.wikipedia!!)
                        }, modifier = Modifier.fillMaxWidth().height(56.dp), colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.tertiary
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info, contentDescription = "Wikipedia", modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.size(12.dp))
                        Text(
                            text = stringResource(R.string.bt_wikipedia), fontSize = 16.sp, fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))
            }

    }
}

@Composable
private fun RocketError(onBack: () -> Unit, viewModel: RocketDetailViewModel) {
    Box(
        modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(stringResource(R.string.rocket_not_found))
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {viewModel.loadRocket()}
            ){
                Text(stringResource(R.string.generic_bt_retry))
            }
            Button(
                onClick = onBack
            ) {
                Text("Volver a la lista")
            }
        }
    }
}

private fun openWikipedia(context: Context, url: String) {
    try {
        // Asegurar que la URL tenga https://
        val validUrl = if (url.startsWith("http://") || url.startsWith("https://")) {
            url
        } else {
            "https://$url"
        }

        val intent = Intent(Intent.ACTION_VIEW, validUrl.toUri())
        context.startActivity(intent)
    } catch (e: Exception) {
        Toast.makeText(context, context.getString(R.string.error_open_link), Toast.LENGTH_SHORT).show()
    }
}
