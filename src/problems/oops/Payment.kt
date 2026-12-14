package problems.oops

interface Payment {
    fun paymentSuccessfull()
}

enum class UpiPaymentsMethod {
    PHONEPE,GPAY,NAVI,PAYTM
}

class UpiPayment(var payment : UpiPaymentsMethod) : Payment {
    override fun paymentSuccessfull() {
        when(payment) {
            UpiPaymentsMethod.PAYTM -> println("Payment using ${payment.name}")
            UpiPaymentsMethod.PHONEPE -> println("Payment using ${payment.name}")
            UpiPaymentsMethod.GPAY -> println("Payment using ${payment.name}")
            UpiPaymentsMethod.NAVI -> println("Payment using ${payment.name}")
        }
    }
}

class CreditCardPayment() : Payment {
    override fun paymentSuccessfull() {
        println("Payment using credit card")
    }

}

class NetBankingPayment() : Payment {
    override fun paymentSuccessfull() {
        println("Payment using Netbanking")
    }

}

fun main() {
    var pay : Payment = UpiPayment(UpiPaymentsMethod.GPAY)
    pay.paymentSuccessfull()
}