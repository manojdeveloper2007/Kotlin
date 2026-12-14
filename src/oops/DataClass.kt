package oops

data class DataClass(var rollno : Int , var name : String) {
    fun greet() {
        println("Hello , ${this.name} , your roll no is ${this.rollno}")
    }
}

fun main() {
    val obj1 = DataClass(8015 , "Manoj")
    obj1.greet()

    val obj2 = obj1.copy(
        name = "Sanjay"
    )
    obj2.greet()

    println("$obj1  $obj2")
    obj1.rollno = 8049
    println("$obj1  $obj2")
}