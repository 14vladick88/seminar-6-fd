package seminar.task02

import kotlin.test.*

class Task02Test {
    @Test fun `учитываются и наличие и бюджет`() {
        val products = listOf(Product("Мяч", 500, true), Product("Зонт", 200, false), Product("Кружка", 150, true))
        assertEquals(listOf("Кружка"), affordableNames(products, 300))
    }
    @Test fun `точная граница и бесплатный товар`() {
        val products = listOf(Product("А", 0, true), Product("Б", 90, true), Product("В", 91, true))
        assertEquals(listOf("А", "Б"), affordableNames(products, 90))
        assertEquals(listOf("А"), affordableNames(products, 0))
        assertEquals(emptyList(), affordableNames(products, -1))
    }
    @Test fun `названия сохраняют порядок и повторы`() {
        val products = mutableListOf(Product("Б", 20, true), Product("А", 10, true), Product("Б", 20, true))
        val before = products.toList()
        assertEquals(listOf("Б", "А", "Б"), affordableNames(products, 100))
        assertEquals(before, products)
        assertEquals(emptyList(), affordableNames(emptyList(), 100))
    }
    @Test fun `баллы разбираются после удаления внешних пробелов`() {
        assertEquals(listOf(42, 9, 0, 100), validScores(listOf(" 42 ", "\t9\n", "0", "100")))
    }
    @Test fun `ошибочные и слишком большие числа пропускаются`() {
        assertEquals(listOf(5), validScores(listOf("нет", "", " ", "1.5", "1 0", "-1", "101", "999999999999999999999", "5")))
    }
    @Test fun `повторные баллы сохраняются и вход не меняется`() {
        val input = mutableListOf("60", "2", "60")
        assertEquals(listOf(60, 2, 60), validScores(input))
        assertEquals(listOf("60", "2", "60"), input)
    }
    @Test fun `пустой ввод и отсутствие допустимых баллов`() {
        assertEquals(emptyList(), validScores(emptyList()))
        assertEquals(emptyList(), validScores(listOf("-20", "300", "ошибка")))
    }
}
