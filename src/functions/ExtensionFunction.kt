package functions

fun main() {
    print("Enter your name : ")
    var name = readLine()

    println(greet(name))

    println("Reverse of the Name is ${name?.lowercase()?.reverse()?:"Null Value to reverse"}")

}

//Normal function
fun greet(name : String?) : String {
    return "Hello $name"
}

//Extension function
fun String.reverse() : String {
    return buildString {
        for (i in this@reverse.lastIndex downTo 0) {
            append(this@reverse[i])
        }
    }
}