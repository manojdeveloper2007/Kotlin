package fundamentals

//read only collections
var readOnlyList = listOf(1,2,3,4,5,6,1,2,3)
var readOnlySet : Set<Int> = setOf<Int>(1,2,34,4,5,3,1,1,1)
var readOnlyMap : Map<Int , String> = mapOf(8015 to "Manoj" , 8049 to "Sanjay")

fun main() {
    println(readOnlyList.last())

    for(numbers in readOnlyList) {
        println(numbers)
    }

    println(readOnlySet)

    println(readOnlyMap.keys)
    println(readOnlyMap.values)

}