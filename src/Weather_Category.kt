fun main(){
    print("Enter your temperature : ")
    val temp = readln().toInt()

    if(temp >= 40)
        println("Very Hot")
    else if(temp >= 30)
        println("Hot")
    else if(temp >= 20)
        println("Warm")
    else if(temp >= 10)
        println("Cold")
    else
        println("Very Cold")

}