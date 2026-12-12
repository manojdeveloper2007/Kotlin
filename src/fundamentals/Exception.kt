package fundamentals

import java.text.NumberFormat

fun main() {
    try {
        var num1 = readln().toInt()
        var num2 = readln().toInt()
        var result = num1 / num2
        println("Result : $result")
    }

    catch (e : NumberFormatException) {
        println("Number format exception")
    }

    catch (e : NullPointerException) {
        println("The value could be null")
    }

    catch(e : ArithmeticException) {
        println("Divisor cannot be zero")
    }

    finally {
        println("Either try or catch block executed")
    }

}