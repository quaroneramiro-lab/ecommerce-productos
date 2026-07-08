import com.google.gson.Gson
import com.google.gson.annotations.SerializedName
import okhttp3.OkHttpClient
import okhttp3.Request

// URL de la API que tiene el listado de productos (la que pide la consigna)
const val API_URL = "https://jsonkeeper.com/b/MX0A"

// Modelo de cada producto que viene en el JSON
data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val currency: String,
    @SerializedName("in_stock") val inStock: Boolean
)

// El JSON viene envuelto en un objeto que adentro tiene la lista "products"
data class ProductResponse(
    val products: List<Product>
)

fun main() {
    // Cliente que usamos para hacer la llamada HTTP
    val client = OkHttpClient()

    // Armamos el pedido (request) GET a la API
    val request = Request.Builder()
        .url(API_URL)
        .build()

    println("Conectando a la API...\n")

    try {
        // Ejecutamos la llamada y usamos la respuesta
        client.newCall(request).execute().use { response ->

            // Si la API no respondió bien, avisamos y cortamos
            if (!response.isSuccessful) {
                println("Error: la API respondió con el código ${response.code}")
                return
            }

            // Tomamos el cuerpo de la respuesta (el JSON como texto)
            val body = response.body?.string()
            if (body == null) {
                println("Error: la respuesta vino vacía")
                return
            }

            // Convertimos (parseamos) ese JSON a nuestros objetos de Kotlin
            val data = Gson().fromJson(body, ProductResponse::class.java)

            // Mostramos el listado por consola
            println("Listado de productos:")
            println("---------------------------------------------")
            for (product in data.products) {
                val stock = if (product.inStock) "En stock" else "Sin stock"
                println("${product.name} - ${product.price} ${product.currency}  ($stock)")
            }
            println("---------------------------------------------")
            println("Total de productos: ${data.products.size}")
        }
    } catch (e: Exception) {
        // Si pasa algo (no hay internet, la API se cayó, etc.) lo mostramos
        println("Hubo un problema al conectarse con la API: ${e.message}")
    }
}
