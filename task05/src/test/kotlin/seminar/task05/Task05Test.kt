package seminar.task05

import kotlin.test.*

class Task05Test {
    @Test fun `имена фильтруются с включённой границей`() {
        val source = sequenceOf(Student("А", 59), Student("Б", 60), Student("В", 95), Student("Б", 61))
        assertEquals(listOf("Б", "В", "Б"), passingNames(source, 60).toList())
    }
    @Test fun `создание результата не читает источник`() {
        var visited = 0
        val source = sequence { visited++; yield(Student("А", 80)) }
        val result = passingNames(source, 70)
        assertEquals(0, visited, "Источник прочитан до терминальной операции")
        assertEquals(listOf("А"), result.toList())
        assertEquals(1, visited)
    }
    @Test fun `потребитель может остановить чтение имён`() {
        val source = sequence {
            yield(Student("А", 10))
            yield(Student("Б", 90))
            error("Лишнее чтение после первого подходящего ученика")
        }
        assertEquals(listOf("Б"), passingNames(source, 50).take(1).toList())
        assertEquals(emptyList(), passingNames(emptySequence(), 0).toList())
    }
    @Test fun `фильтрация выполняется до преобразования`() {
        assertEquals(listOf(-2, -4), selectValues(sequenceOf(1, 2, 3, 4, 6), 2, { it % 2 == 0 }, { -it }))
    }
    @Test fun `источник не читается после набора результата`() {
        val source = sequence {
            yield(1); yield(2); yield(3); yield(4)
            error("Источник прочитан после набора двух результатов")
        }
        assertEquals(listOf(20, 40), selectValues(source, 2, { it % 2 == 0 }, { it * 10 }))
    }
    @Test fun `функции вызываются только для нужных элементов`() {
        val checked = mutableListOf<Int>()
        val transformed = mutableListOf<Int>()
        val result = selectValues(sequenceOf(1, 2, 3, 4, 5), 2,
            { checked.add(it); it % 2 == 0 },
            { transformed.add(it); it + 100 })
        assertEquals(listOf(102, 104), result)
        assertEquals(listOf(1, 2, 3, 4), checked)
        assertEquals(listOf(2, 4), transformed)
    }
    @Test fun `нулевой лимит не касается источника и функций`() {
        val source = Sequence<Int> { error("Источник даже не должен создавать итератор") }
        assertEquals(emptyList(), selectValues(source, 0, { error("Лишний predicate") }, { error("Лишний transform") }))
    }
    @Test fun `отрицательный лимит отвергается до чтения`() {
        val source = Sequence<Int> { error("Источник не должен читаться") }
        assertFailsWith<IllegalArgumentException> { selectValues(source, -1, { true }, { it }) }
    }
    @Test fun `конечный источник может содержать меньше нужного`() {
        assertEquals(listOf(7, 7), selectValues(sequenceOf(7, -1, 7), 5, { it > 0 }, { it }))
        assertEquals(emptyList(), selectValues(sequenceOf(1, 2), 3, { false }, { error("Лишний transform") }))
        assertEquals(emptyList(), selectValues(emptySequence(), 1, { true }, { it }))
    }
    @Test fun `одноразовая последовательность читается один раз`() {
        assertEquals(listOf(10, 8), selectValues(sequenceOf(5, 4, 3).constrainOnce(), 2, { true }, { it * 2 }))
    }
}
