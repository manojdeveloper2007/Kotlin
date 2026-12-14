package oops

class NormalClass(var id : Int , var name : String) {
    fun greet() : Unit {
        print("Hello ${this.name} , your roll no is ${this.id}\n")
    }
}


fun main() {
    val obj1 = NormalClass(8015 , "Manoj")
    obj1.greet()

    val obj2 = NormalClass(8015 , "Manoj")
    obj2.greet()

    println(obj1 == obj2)
    println(obj1)
}