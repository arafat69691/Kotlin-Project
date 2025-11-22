class BankAccount {
    private var balance: Double = 0.0
    private var flag = true
    fun deposit(amount: Int) {
        if (amount > 0) {
            balance += amount
            println("Deposit Successful. Your balance is = $balance")


            if (flag && balance >= 70000) {
                val percent = balance * (4 / 100.0)
                balance -= percent
                flag = false
                println("4% deduction applied! Deducted = $percent \nYour new balance is = $balance")

            }
        } else {
            println("Deposit valid amount")
        }
    }

    fun withdraw(amount: Int) {
        if (amount > 0) {
            if (amount <= balance) {
                balance -= amount
                println("Withdraw Successful. Remaining balance = $balance")
            } else {
                println("Insufficient balance!")
            }
        } else {
            println("Withdraw valid amount")
        }
    }

    fun account() {
        println("Your balance is = $balance")
    }
}

fun main() {
    val bk = BankAccount()
    bk.deposit(30000)
    bk.account()
    bk.withdraw(15000)
    bk.account()
    bk.deposit(60000)
    bk.deposit(5000)
}
