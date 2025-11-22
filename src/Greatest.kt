import kotlin.math.abs
import kotlin.math.max

fun main(){
    val line = readLine()!!.split(" ")
    val a = line[0].toInt()
    val b = line[1].toInt()
    val s = line[2].toInt()

    val x = max (a,b)
    val c = max(x,s)
    println(c)
}