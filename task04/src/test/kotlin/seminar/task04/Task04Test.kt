package seminar.task04

import kotlin.test.*

class Task04Test {
    @Test fun `пустая корзина даёт нулевой чек`() {
        assertEquals(Receipt(0, 0L), receipt(emptyList()))
    }
    @Test fun `считаются штуки и стоимость всех строк`() {
        assertEquals(Receipt(6, 670L), receipt(listOf(CartLine("А", 120, 4), CartLine("Б", 95, 2))))
    }
    @Test fun `нулевое количество и бесплатные товары`() {
        assertEquals(Receipt(7, 0L), receipt(listOf(CartLine("А", 300, 0), CartLine("Б", 0, 7))))
    }
    @Test fun `одинаковые названия не объединяют строки`() {
        assertEquals(Receipt(5, 80L), receipt(listOf(CartLine("А", 10, 2), CartLine("А", 20, 3))))
    }
    @Test fun `произведение и сумма считаются в Long`() {
        assertEquals(Receipt(4, 8_000_000_000L), receipt(listOf(CartLine("А", 2_000_000_000, 3), CartLine("Б", 2_000_000_000, 1))))
    }
    @Test fun `вызовы независимы и корзина не меняется`() {
        val cart = mutableListOf(CartLine("А", 8, 2))
        val before = cart.toList()
        assertEquals(Receipt(2, 16L), receipt(cart))
        assertEquals(Receipt(0, 0L), receipt(emptyList()))
        assertEquals(Receipt(2, 16L), receipt(cart))
        assertEquals(before, cart)
    }
}
