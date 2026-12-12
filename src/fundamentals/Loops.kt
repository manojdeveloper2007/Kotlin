package fundamentals

fun main() {
    /*
        *
        * *
        * * *
        * * * *
        * * * * *

     */

//    var n = readln().toInt()
//
////    using for loop
//    for (i in 0 until  n) {
//        for (j in 0 .. i) {
//            print("* ")
//        }
//        println()
//    }

    var arr = mutableListOf<String>()

    var num = readln().toInt()

    var i = 0

    while (i < num) {
        var name = readLine() ?: "None"
        arr.add(name)
        i++
    }

    for (names in arr) {
        println(names)
    }

    println()

    println(arr)

}