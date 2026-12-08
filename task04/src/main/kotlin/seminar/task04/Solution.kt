package seminar.task04

data class CartLine(val name: String, val unitPrice: Int, val quantity: Int)
data class Receipt(val totalItems: Int, val totalCost: Long)

fun receipt(lines: List<CartLine>): Receipt {
    TODO("Рассчитайте количество товаров и стоимость через fold")
}
