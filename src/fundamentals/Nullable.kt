package fundamentals

import java.util.Locale
import java.util.Locale.getDefault
import kotlin.time.Duration.Companion.hours
import kotlin.time.Duration.Companion.minutes

fun main() {
//    addition
    var num1 = (readln().toIntOrNull()?.plus(10))?:1
    var num2 = readln().toIntOrNull()?:1

    println(num1.hours)

    var num3 = readln().toIntOrNull()
    println("Addition of two numbers is ${num1 + num2}")

    println(num3?.times(10) ?: -1)
}