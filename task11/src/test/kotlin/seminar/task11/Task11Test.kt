package seminar.task11

import kotlin.test.Test
import kotlin.test.assertEquals

class Task11Test {
    @Test
    fun `остановка после ответа`() {
        val source = sequence {
            yield("  ")
            yield(" 10:00 ")
            yield(" 10:30 ")
            error("После первого свободного окна источник читать не нужно")
        }
        assertEquals("10:30", firstAvailable(source, setOf("10:00")))
    }

    @Test
    fun `первое окно и отсутствие результата`() {
        assertEquals("09:00", firstAvailable(sequenceOf("09:00", "09:30"), emptySet()))
        assertEquals(null, firstAvailable(sequenceOf(" ", "А"), setOf("А")))
        assertEquals(null, firstAvailable(emptySequence(), emptySet()))
    }
}
