package oops.abstractClasses

abstract class Shapes {
    abstract fun area() : Float

    fun greet() {
        println("Iam a abstract class")
    }
}

class Circle(var radius : Float) : Shapes() {
    override fun area(): Float {
        return radius * radius
    }
}

class Rectangle(var height : Float , var width : Float) : Shapes() {
    override fun area(): Float {
        return height * width
    }
}

//Sealed classes
sealed class Vehicle {
    data class BMW(var price: Float) : Vehicle()
    data class Audi(var price: Float) : Vehicle()
    data class Kawasaki(var price: Float) : Vehicle()

    fun display() {
        println("This is a Car")
    }
}


class BMW(var price : Float , var name : String = "BMW") : Vehicle() {
    fun details() {
        println("Name : $name \nPrice : $price")
    }
}

class Audi(var price : Float , var name : String = "BMW") : Vehicle() {
    fun details() {
        println("Name : $name \nPrice : $price")
    }
}

class Kawasaki(var price : Float , var name : String = "Kawasaki") : Vehicle() {

}

fun handleVehicles(vararg vehicles : Vehicle) {
    for (veh in vehicles) {
        var output = when(veh) {
            is BMW -> "This is a BMW car"
            is Audi -> "Amazing audi car"
            is Kawasaki -> "World fastest kawasaki bike"
            is Vehicle.Audi -> "Amazing audi car"
            is Vehicle.BMW ->  "This is a BMW car"
            is Vehicle.Kawasaki -> "World fastest kawasaki bike"
        }
        println(output)
    }
}


fun main() {
    val bmw : Vehicle = BMW(12009321f)
    val audi : Vehicle = Audi(43200000f)
    val kawasaki : Vehicle = Kawasaki(11112321f)

    handleVehicles(bmw , kawasaki , audi)
}