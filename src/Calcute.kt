fun main() {

    val line1 = readLine()!!.split(" ")
    val code1 = line1[0].toInt()
    val qty1 = line1[1].toInt()
    val price1 = line1[2].toDouble()


    val line2 = readLine()!!.split(" ")
    val code2 = line2[0].toInt()
    val qty2 = line2[1].toInt()
    val price2 = line2[2].toDouble()


    val total = qty1 * price1 + qty2 * price2


    println("VALOR A PAGAR: R$ %.2f".format(total))
}
