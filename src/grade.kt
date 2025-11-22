fun main()
{
    print("Enter your Mark : ")
    val mark = readln().toInt()

    if(mark < 0 || mark > 100)
    {
        println("Enter valid Number ")
        return
    }
    if(mark >= 95)
        println("A+")
    else if(mark >= 90)
        println("A")
    else if(mark >= 80)
        println("B")
    else if(mark >= 70)
        println("C")
    else if(mark>=60)
        println("D")
    else if(mark>=50)
        println("E")
    else
        println("Fail")
}



