package seminar.task06

import kotlin.test.Test
import kotlin.test.assertEquals

class Task06Test {
    @Test
    fun `порядок и повторы`() {
        assertEquals(listOf("Квиз", "Квиз"), program(listOf("Квиз", "Шахматы", "Квиз")) { it.length == 4 })
    }

    @Test
    fun `вызовы предиката`() {
        val visited = mutableListOf<String>()
        assertEquals(emptyList(), program(listOf("А", "Б")) { visited.add(it); false })
        assertEquals(listOf("А", "Б"), visited)
        assertEquals(emptyList(), program(emptyList()) { error("Лишний вызов") })
    }
}
