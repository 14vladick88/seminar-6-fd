package seminar.task01

fun applyTwice(value: Int, operation: (Int) -> Int): Int {
    TODO("Примените переданную функцию дважды")
}

fun <T, R> transformList(values: List<T>, transform: (T) -> R): List<R> {
    TODO("Преобразуйте каждый элемент списка")
}

fun normalizeName(name: String): String {
    return name.trim().lowercase()
}

fun normalizeNames(names: List<String>): List<String> {
    TODO("Передайте ссылку на normalizeName в transformList")
}
