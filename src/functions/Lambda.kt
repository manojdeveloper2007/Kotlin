package functions

fun main() {
    var numbers = intArrayOf(1,43,2)

    var evenNumber = numbers.filter {
        it % 2 == 0
    }

    println(evenNumber)

    var sum = numbers.reduce {
        acc, i -> acc + i
    }

    println(sum)


    var greet ={
        name : String -> String
            print("Hello $name")
    }

    greet("Manoj")
}