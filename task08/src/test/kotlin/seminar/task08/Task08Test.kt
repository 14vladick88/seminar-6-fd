package seminar.task08

import kotlin.test.Test
import kotlin.test.assertEquals

class Task08Test {
    @Test
    fun `порядок остановок`() {
        assertEquals(listOf("Парк", "Парк", "Музей"), visitedStops(listOf(Day(listOf("Парк", "Депо")), Day(emptyList()), Day(listOf("Парк", "Музей"))), setOf("Депо")))
    }

    @Test
    fun `пустой результат`() {
        assertEquals(emptyList(), visitedStops(listOf(Day(listOf("А"))), setOf("А")))
        assertEquals(emptyList(), visitedStops(emptyList(), emptySet()))
    }
}
