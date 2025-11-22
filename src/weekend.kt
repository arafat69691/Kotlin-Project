fun main(){
    print("Enter your day number : ")
    val day : Int = readln().toInt()

    if(day%7 == 1 || day == 1)
    {
        println("Saturday")
    }
    else if(day%7 == 2 || day ==2)
    {
        println("Sunday")
    }
    else if (day%7 == 3 || day == 3)
    {
        println("Monday")
    }
    else if(day%7 == 4 || day == 4)
    {
        println("Tuesday")
    }
    else if(day%7 == 5 || day == 5)
    {
        println("Wednesday")
    }
    else if(day%7 == 6 || day == 6)
    {
        println("Thursday")

    }
    else if(day%7 == 0 || day == 7 )
    {
        println("Friday")
    }


}
