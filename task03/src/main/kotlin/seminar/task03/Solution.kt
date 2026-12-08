package seminar.task03

data class Item(val name: String, val category: String?)
data class Order(val customer: String, val items: List<Item>)

fun allItems(orders: List<Order>): List<Item> {
    TODO("Соберите позиции всех заказов в один список")
}

fun itemsByCategory(orders: List<Order>): Map<String, List<Item>> {
    TODO("Сгруппируйте позиции заказов по категориям")
}
