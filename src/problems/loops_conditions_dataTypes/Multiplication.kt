package problems.loops_conditions_dataTypes

fun main() {
    print("Enter the number : ")
    var num : Int = readLine()?.toIntOrNull() ?: 1

    for (i in 1 .. 10) {
        println("$num * $i = ${num * i}")
    }

}