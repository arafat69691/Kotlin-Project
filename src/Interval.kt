//import add


fun main(){
    val x = readLine()!!.toDouble()

    if(x < 0 || x > 100)
    {
        println("Fora de intervalo")
    }

    else if(x in 0.00..25.0){
        println("Intervalo [0,25]")
    }
    else if(x in 25.01 .. 50.0){
        println("Intervalo (25,50]")
    }
    else if(x in 50.01 .. 75.0){
        println("Intervalo (50,75]")
    }
    else if(x in 75.01 .. 100.0){
        println("Intervalo (75,100]")
    }

}


