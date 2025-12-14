import com.google.gson.annotations.SerializedName

data class Rocket(
    @SerializedName("height")
    val height: Height?,
    @SerializedName("diameter")
    val dimensions: Dimensions?,
    @SerializedName("mass")
    val weight: Weight?,
    @SerializedName("first_stage")
    val firstStage: FirstStage?,
    @SerializedName("second_stage")
    val secondStage: SecondStage?,
    @SerializedName("engines")
    val engines: Engines?,
    @SerializedName("landing_legs")
    val landingLegs: LandingLegs?,
    @SerializedName("payload_weights")
    val payloadWeights: List<PayloadWeight>?,
    @SerializedName("flickr_images")
    val image: List<String>?,
    @SerializedName("name")
    val rocketName: String,
    @SerializedName("type")
    val type: String?,
    @SerializedName("active")
    val active: Boolean,
    @SerializedName("stages")
    val stages: Int?,
    @SerializedName("boosters")
    val boosters: Int?,
    @SerializedName("cost_per_launch")
    val costPerLaunch: Long?, // Usamos Long para números grandes de costo
    @SerializedName("success_rate_pct")
    val successRatePct: Int?,
    @SerializedName("first_flight")
    val firstFlight: String?,
    @SerializedName("country")
    val country: String?,
    @SerializedName("company")
    val company: String?,
    @SerializedName("wikipedia")
    val wikipedia: String?,
    @SerializedName("description")
    val description: String?,
    @SerializedName("id")
    val id: String?
)

// --- Clases para Dimensiones (Altura y Diámetro) ---

data class Height(
    @SerializedName("meters")
    val meters: Double?,
    @SerializedName("feet")
    val feet: Double?
)

// Como Diameter tiene la misma estructura que Height, puedo reutilizarla, pero para mayor claridad:
data class Dimensions(
    @SerializedName("meters")
    val meters: Double?,
    @SerializedName("feet")
    val feet: Double?
)

// --- Clase para Masa ---

data class Weight(
    @SerializedName("kg")
    val kg: Int?,
    @SerializedName("lb")
    val lb: Int?
)

// --- Clases para Empuje (Thrust) ---

data class Thrust(
    @SerializedName("kN")
    val kN: Int?,
    @SerializedName("lbf")
    val lbf: Int?
)

// --- Clases para Primera Etapa ---

data class FirstStage(
    @SerializedName("thrust_sea_level")
    val thrustSeaLevel: Thrust?,
    @SerializedName("thrust_vacuum")
    val thrustVacuum: Thrust?,
    @SerializedName("reusable")
    val reusable: Boolean?,
    @SerializedName("engines")
    val engines: Int?,
    @SerializedName("fuel_amount_tons")
    val fuelAmountTons: Double?,
    @SerializedName("burn_time_sec")
    val burnTimeSec: Int?
)

// --- Clases para Segunda Etapa ---

data class SecondStage(
    @SerializedName("thrust")
    val thrust: Thrust?,
    @SerializedName("payloads")
    val payloads: Payloads?,
    @SerializedName("reusable")
    val reusable: Boolean?,
    @SerializedName("engines")
    val engines: Int?,
    @SerializedName("fuel_amount_tons")
    val fuelAmountTons: Double?,
    @SerializedName("burn_time_sec")
    val burnTimeSec: Int?
)

data class Payloads(
    @SerializedName("composite_fairing")
    val compositeFairing: CompositeFairing?,
    @SerializedName("option_1")
    val option1: String?
)

data class CompositeFairing(
    @SerializedName("height")
    val height: Height?,
    @SerializedName("diameter")
    val dimensions: Dimensions?
)

// --- Clases para Motores (Engines) ---

data class Engines(
    @SerializedName("isp")
    val isp: Isp?,
    @SerializedName("thrust_sea_level")
    val thrustSeaLevel: Thrust?,
    @SerializedName("thrust_vacuum")
    val thrustVacuum: Thrust?,
    @SerializedName("number")
    val number: Int?,
    @SerializedName("type")
    val type: String?,
    @SerializedName("version")
    val version: String?,
    @SerializedName("layout")
    val layout: String?,
    @SerializedName("engine_loss_max")
    val engineLossMax: Int?,
    @SerializedName("propellant_1")
    val propellant1: String?,
    @SerializedName("propellant_2")
    val propellant2: String?,
    @SerializedName("thrust_to_weight")
    val thrustToWeight: Double?
)

data class Isp(
    @SerializedName("sea_level")
    val seaLevel: Int?,
    @SerializedName("vacuum")
    val vacuum: Int?
)

// --- Clase para Patas de Aterrizaje (Landing Legs) ---

data class LandingLegs(
    @SerializedName("number")
    val number: Int?,
    @SerializedName("material")
    val material: String? // Puede ser null
)

// --- Clase para Pesos de Carga Útil (Payload Weights) ---

data class PayloadWeight(
    @SerializedName("id")
    val id: String?,
    @SerializedName("name")
    val name: String?,
    @SerializedName("kg")
    val kg: Int?,
    @SerializedName("lb")
    val lb: Int?
)
