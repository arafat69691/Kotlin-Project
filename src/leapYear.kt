fun main()
{
    print("Enter your Age : ")
    val age = readln().toInt()
    if(age < 0)
    {
        println("Invalid age !")
        return
    }

    if(age >= 18)
    {
        println("Eligible for vote ")
    }
    else
    {
        println("Not eligible to vote")
    }
}
