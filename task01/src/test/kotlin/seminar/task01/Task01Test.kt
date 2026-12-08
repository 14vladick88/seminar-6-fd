package seminar.task01

import kotlin.test.*

class Task01Test {
    @Test fun `второй вызов получает результат первого`() {
        assertEquals(11, applyTwice(1) { it * 4 - 1 })
        assertEquals(-8, applyTwice(-2) { it * 2 })
    }
    @Test fun `операция вызывается ровно два раза`() {
        val arguments = mutableListOf<Int>()
        assertEquals(12, applyTwice(6) { arguments.add(it); it + 3 })
        assertEquals(listOf(6, 9), arguments)
    }
    @Test fun `исключение операции не скрывается`() {
        val failure = IllegalStateException("ошибка операции")
        assertSame(failure, assertFailsWith<IllegalStateException> {
            applyTwice(0) { throw failure }
        })
    }
    @Test fun `преобразование меняет тип элементов`() {
        assertEquals(listOf("n=2", "n=-4", "n=2"), transformList(listOf(2, -4, 2)) { "n=$it" })
        assertEquals(listOf(4, 0), transformList(listOf(listOf(1, 2, 3, 4), emptyList<Int>())) { it.size })
    }
    @Test fun `преобразование поддерживает nullable типы`() {
        assertEquals(listOf(0, 3, 0), transformList(listOf(null, "abc", "")) { it?.length ?: 0 })
        assertEquals(listOf(null, "2"), transformList(listOf(1, 2)) { if (it == 1) null else it.toString() })
    }
    @Test fun `преобразование вызывается слева направо по одному разу`() {
        val visited = mutableListOf<Int>()
        val input = mutableListOf(8, 3, 8)
        assertEquals(listOf(1, 2, 3), transformList(input) { visited.add(it); visited.size })
        assertEquals(listOf(8, 3, 8), visited)
        assertEquals(listOf(8, 3, 8), input)
    }
    @Test fun `пустой список не вызывает преобразование`() {
        assertEquals(emptyList(), transformList<Int, String>(emptyList()) { error("Лишний вызов") })
    }
    @Test fun `имена очищаются без удаления повторов и пустых строк`() {
        val input = mutableListOf("  МИША ", "\tANNA\n", " ", "МИША")
        assertEquals(listOf("миша", "anna", "", "миша"), normalizeNames(input))
        assertEquals("  МИША ", input.first())
        assertEquals(emptyList(), normalizeNames(emptyList()))
    }
}
