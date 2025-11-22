fun main()
{
    print("Enter your first number : ")
    val num = readln().toDouble()
    print("Enter your second number : ")
    val num1 = readln().toDouble()
    print("Operator -> + - * /")
    val operator = readln()

    val result = when(operator){
        "+"-> num+num1
        "-"->num-num1
        "*" ->num*num1
        "/" ->if(num1 != 0.0) num/num1 else "Please Zero diben na! "
        else -> "Invalid Number"
    }
    println("Result = $result")
}
