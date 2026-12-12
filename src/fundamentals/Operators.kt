package fundamentals

fun main() {
    print("Enter your Name : ")
    var name : String = readln()
    print("Enter your age : ")
    var age = readln().toInt()

    var isElgible = (age >= 18) && (!name.isEmpty())
    print("you are eligible $isElgible\n")
    println("Hello $name")

    var homeAddress = readLine()
    println(homeAddress)
}