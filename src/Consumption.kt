fun main(){
    val x = readLine()!!.toInt()
    val y = readLine()!!.toFloat()

    val km: Float = x/y
    println("%.3f km/l".format(km))
}