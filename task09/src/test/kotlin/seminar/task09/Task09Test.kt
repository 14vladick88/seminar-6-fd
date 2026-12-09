package seminar.task09

import kotlin.test.Test
import kotlin.test.assertEquals

class Task09Test {
    @Test
    fun `только успешные попытки`() {
        assertEquals(mapOf("Ира" to 2, "Ян" to 3), repeatSolvers(listOf(Attempt("Ира", true), Attempt("Лев", true), Attempt("Ян", true), Attempt("Ира", false), Attempt("Ян", true), Attempt("Лев", false), Attempt("Ира", true), Attempt("Ян", true))))
    }

    @Test
    fun `без повторных успехов`() {
        assertEquals(emptyMap(), repeatSolvers(emptyList()))
        assertEquals(emptyMap(), repeatSolvers(listOf(Attempt("Ира", false), Attempt("Ира", false))))
    }
}
