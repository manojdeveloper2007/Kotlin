package fundamentals

fun main() {
    print("Enter Amount to Deposit : ")
    var balance = readLine()?.toIntOrNull() ?: 0

    println("1 . Deposit \n2 . Withdraw\n3 . Check balance")
    var choice = readLine()?.toIntOrNull()

    var result = if (choice == 1) {
        print("Enter Amount to deposit : ")
        var amount = readLine() ?. toIntOrNull() ?: 0
        balance += amount
        "The amount updated successfully"
    } else if (choice == 2) {
        print("Enter amount to withdraw : ")
        var amount = readLine()?.toIntOrNull()?:0
        var result = if (amount <= balance) {
            balance -= amount
            "Withdraw successfully"
        }else{
            "Insufficient balance to withdraw"
        }

        result
    }
    else if (choice == 3) {
        balance
    } else {
        "Something wrong on choice"
    }

    print(result)
}