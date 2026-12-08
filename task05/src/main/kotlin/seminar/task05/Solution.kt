package seminar.task05

data class Student(val name: String, val score: Int)

fun passingNames(students: Sequence<Student>, minScore: Int): Sequence<String> {
    TODO("Верните ленивую последовательность имён прошедших учеников")
}

fun selectValues(
    source: Sequence<Int>,
    limit: Int,
    predicate: (Int) -> Boolean,
    transform: (Int) -> Int,
): List<Int> {
    TODO("Получите первые подходящие значения без лишних вычислений")
}
