package seminar.task10

import kotlin.test.Test
import kotlin.test.assertEquals

class Task10Test {
    @Test
    fun `промежуточный максимум`() {
        assertEquals(Attendance(2, 6), attendance(listOf(4, -3, 5, -4)))
    }

    @Test
    fun `пустой зал и граничные максимумы`() {
        assertEquals(Attendance(0, 0), attendance(emptyList()))
        assertEquals(Attendance(0, 3), attendance(listOf(3, -3)))
        assertEquals(Attendance(7, 7), attendance(listOf(2, 5)))
    }
}
