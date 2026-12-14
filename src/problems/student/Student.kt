package problems.student

data class Student(private var id : Int ,private var name : String ,private var marks : List<Double>) {
    fun sumOftheMarks() : Double {
        return marks.reduce { acc, d -> acc + d }
    }

    fun average() : Double {
        return sumOftheMarks() / marks.size
    }

    fun getName() : String {
        return this.name
    }

}

fun main() {
    var student1 : Student = Student(8015,"Manoj",listOf(98.4,90.0 , 100.toDouble(),87.toDouble(),92.toDouble()))
    println("Average of ${student1.getName()} is ${student1.average()}")
}

