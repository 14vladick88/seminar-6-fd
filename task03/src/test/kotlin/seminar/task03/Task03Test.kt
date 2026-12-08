package seminar.task03

import kotlin.test.*

class Task03Test {
    private val a = Item("Мяч", "Спорт")
    private val b = Item("Сок", "Еда")
    private val c = Item("Шапка", "Одежда")

    @Test fun `позиции собираются в порядке заказов`() {
        assertEquals(listOf(a, b, c), allItems(listOf(Order("А", listOf(a, b)), Order("Б", listOf(c)))))
    }
    @Test fun `пустые заказы не мешают и повторы сохраняются`() {
        assertEquals(listOf(a, a), allItems(listOf(Order("А", emptyList()), Order("А", listOf(a, a)), Order("Б", emptyList()))))
        assertEquals(emptyList(), allItems(emptyList()))
    }
    @Test fun `категории собираются из разных заказов`() {
        val d = Item("Ракетка", "Спорт")
        val result = itemsByCategory(listOf(Order("А", listOf(a, b)), Order("Б", listOf(d, c))))
        assertEquals(mapOf("Спорт" to listOf(a, d), "Еда" to listOf(b), "Одежда" to listOf(c)), result)
    }
    @Test fun `null объединяется с явной категорией Без категории`() {
        val x = Item("Подарок", null)
        val y = Item("Сюрприз", "Без категории")
        assertEquals(mapOf("Без категории" to listOf(x, y, x)), itemsByCategory(listOf(Order("А", listOf(x, y, x)))))
    }
    @Test fun `пустая строка является отдельной категорией`() {
        val x = Item("А", "")
        val y = Item("Б", null)
        assertEquals(mapOf("" to listOf(x), "Без категории" to listOf(y)), itemsByCategory(listOf(Order("А", listOf(x, y)))))
    }
    @Test fun `без позиций нет групп`() {
        assertEquals(emptyMap(), itemsByCategory(emptyList()))
        assertEquals(emptyMap(), itemsByCategory(listOf(Order("А", emptyList()))))
    }
    @Test fun `группировка не меняет исходные списки`() {
        val items = mutableListOf(b, a, b)
        val orders = mutableListOf(Order("А", items))
        assertEquals(mapOf("Еда" to listOf(b, b), "Спорт" to listOf(a)), itemsByCategory(orders))
        assertEquals(listOf(b, a, b), items)
        assertEquals(1, orders.size)
    }
}
