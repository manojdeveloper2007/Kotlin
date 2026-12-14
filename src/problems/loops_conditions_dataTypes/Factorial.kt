package problems.loops_conditions_dataTypes

fun factorial(num: Int?): Int {
    if (num == 1) {
        return 1
    }

    return num?.times(factorial(num - 1)) ?: 0
}

fun main() {
    print("Enter The Number : ")
    val num : Int? = readLine()?.toIntOrNull()?:1
    println("The Factorial of $num is ${factorial(num)}")
}