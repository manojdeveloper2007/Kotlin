package problems.oops

open class Animal() {
    open fun walk() {
        println("Animal is walking")
    }

    open fun sound() {
        println("sound !!!")
    }
}

class Dog() : Animal() {
    override fun walk() {
        println("Dog is walk")
    }

    override fun sound() {
        println("wow wow !!")
    }
}

class Cat() : Animal() {
    override fun walk() {
        println("Cat is walk")
    }

    override fun sound() {
        println("meow !!")
    }
}

object Singleton {
    private var age : Int = 0

    fun getter() : Int {
        return this.age
    }

    fun setter(age : Int) {
        this.age = age
    }

}

fun main() {
    var obj1 : Animal = Dog()
    obj1.sound()
    obj1.walk()

    println(Singleton.getter())
    Singleton.setter(19)
    println(Singleton.getter())
}