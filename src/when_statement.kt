fun main(){
    print("Enter a number : ")
    var day = readln().toInt()
    day %= 7

    when(day)
    {
        0->println("Friday")
        1->println("Saturday")
        2->println("Sunday")
        3->println("Monday")
        4->println("Tuesday")
        5->println("Wednesday")
        6->println("Thursday")
        else -> println("Invalid value")


    }

}