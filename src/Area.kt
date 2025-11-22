fun main(){
    val line = readLine()!!.split(" ")
    val a = line[0].toDouble()
    val b = line[1].toDouble()
    val c = line[2].toDouble()

    val traingle = 1/2.0 * (a*c)
    val radius = 3.14159*(c*c)
    val trapezium = (1/2.0) *(a+b)*c
    val squire = b*b
    val recangle = a*b
    println("TRIANGULO: %.3f".format(traingle))
    println("CIRCULO: %.3f".format(radius))
    println("TRAPEZIO: %.3f".format(trapezium))
    println("QUADRADO: %.3f".format(squire))
    println("QUADRADO: %.3f".format(recangle))
}