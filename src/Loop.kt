import java.util.*

fun main(args: Array<String>) {

   var name = readLine()
    var salary = readLine()!!.toDouble()
    var sell = readLine()!!.toDouble()

    salary += sell*.15
    println("TOTAL = R\$ %.2f".format(salary))

}