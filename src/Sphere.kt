fun main(){
    val r = readLine()!!.toDouble()
    val res = ((4/3.0)*3.14159)*(r*r*r)
    println("VOLUME = %.3f".format(res))
}