open class BankAccount1 () {

    private var balance: Double = 0.0

    fun deposit(amount: Double){
        if(amount>0){
            balance+=amount
            println("$amount Succesfully deposit in your account.")
        }
        else{
            println("Invalid Amount!")
        }
    }
    fun withdraw(amount: Double){
        if(amount>0){
            balance-=amount
            println("$amount Succesfully Withdraw")
        }
    }
   fun getBalance (): Double{
        return balance

    }
}

class SavingsAccount : BankAccount1(){
    fun calculateInterrest(){
        getBalance()
    }
}
class CurrentAccount : BankAccount1(){
    fun calculateInterrest(){

    }
}

fun main(args: Array<String>) {

}