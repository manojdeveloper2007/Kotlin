package problems.loops_conditions_dataTypes

fun main() {
    var string : String = "Manoj Kumar"
    string = string.lowercase()
    var countVowels : Int = 0
    var countConsonants : Int = 0
    var spaces : Int = 0

    for (char in string) {
        if (char in charArrayOf('a','e','i','o','u')) {
            countVowels++
        }

        else if (char == ' ') {
            spaces++
        }

        else{
            countConsonants++
        }
    }

    println("The number of vowels : $countVowels\nThe number of consonants : $countConsonants\nSpaces : $spaces")

}