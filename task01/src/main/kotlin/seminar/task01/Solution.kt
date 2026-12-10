package seminar.task01

fun applyTwice(value: Int, operation: (Int) -> Int): Int {
    return operation(operation(value))
}

fun <T, R> transformList(values: List<T>, transform: (T) -> R): List<R> {
    val result=mutableListOf<R>()
    for(item in values){
        result.add(transform(item))
    }
    return result
}

fun normalizeName(name: String): String {
    return name.trim().lowercase()
}

fun normalizeNames(names: List<String>): List<String> {
    return transformList(names, ::normalizeName)
}
fun main(){
    println(applyTwice(5) { it * 3 })
    println(transformList(listOf("чай", "молоко")) { it.length })
}