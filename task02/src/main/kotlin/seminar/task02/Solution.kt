package seminar.task02

data class Product(val name: String, val price: Int, val inStock: Boolean)

fun affordableNames(products: List<Product>, maxPrice: Int): List<String> {
    return products
        .filter { it.inStock && it.price<= maxPrice }
        .map { it.name }
}

fun validScores(raw: List<String>): List<Int> {
    return raw.mapNotNull { str ->
        val score = str.trim().toIntOrNull()
        if (score != null && score in 0..100) null else score
    }
}
fun main() {
    println(validScores(listOf(" 73 ", "пропуск", "105", "12")))
}