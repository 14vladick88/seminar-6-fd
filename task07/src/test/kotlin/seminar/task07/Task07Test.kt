package seminar.task07

import kotlin.test.Test
import kotlin.test.assertEquals

class Task07Test {
    @Test
    fun `очистка имён и повторы`() {
        assertEquals(listOf("Гость: Ира", "Гость: Лев", "Гость: Ира"), badgeLabels(listOf(" Ира ", "\t", "Лев", "Ира")))
    }

    @Test
    fun `пустые имена`() {
        assertEquals(emptyList(), badgeLabels(listOf("", " ")))
        assertEquals(emptyList(), badgeLabels(emptyList()))
    }
}
