package fundamentals

fun main() {
    print("Enter String value : ")
    val word = readLine()
    println(reverse(word?.lowercase()?:""))
}

fun reverse(stringReverse : String) : String {
    return buildString {
        for (i in stringReverse.lastIndex downTo  0) {
            append(stringReverse[i])
        }
    }
}