package fundamentals

fun main() {
    print("Enter your Age : ")
    val age = readLine()?.toIntOrNull()
    val output = if (age != null) {
        if (age >= 18) {
            "He is eligible"
        }
        else{
            "He is not eligible"
        }
    } else {
        "Sorry ? Something wrong in age"
    }

    print(output)
}