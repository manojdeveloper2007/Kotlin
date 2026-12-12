package fundamentals

fun main() {
    print("Enter Number 1 : ")
    var num1 = readln().toInt()
    print("Enter Number 2 : ")
    var num2 = readln().toInt()
    print("Enter Operator to Perform : ")
    var operator = readln()

    var result = when(operator) {
        "+" -> num1.plus(num2)
        "-" -> num1 - num2
        "*" -> num1 * num2
        "/" -> if (num2 != 0) num1 / num2 else 0
        "%" -> num1 % num2
        else -> 0
    }

    print("Result : $result\n")

    print("Enter Day Number :")
    var day = readLine()?.toIntOrNull()

    var dayName = when (day) {
        1 -> "Monday"
        2 -> "Tuesday"
        3 -> "Wednesday"
        4 -> "Thursday"
        5 -> "Friday"
        6 -> "Saturday"
        7 -> "Sunday"
        else -> "Something wrong"
    }

    print(dayName)
}