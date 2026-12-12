package fundamentals

fun main() {
    var marks = floatArrayOf(98.3f,99f, 100f,32.5f,85.90f)

    println(marks.size)
    println(marks.last())
    println(marks.first())
    println(marks.lastIndex)
    println(marks.hashCode())
    println(marks.sorted().toList())
}