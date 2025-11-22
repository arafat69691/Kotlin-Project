fun main() {
    val N = readLine()!!.toDouble()


    var cents = (N * 100 + 0.5).toInt()


    val notes = intArrayOf(10000, 5000, 2000, 1000, 500, 200)

    val coins = intArrayOf(100, 50, 25, 10, 5, 1)

    println("NOTAS:")
    for (note in notes) {
        val count = cents / note
        println("$count nota(s) de R$ ${"%.2f".format(note / 100.0)}")
        cents %= note
    }

    println("MOEDAS:")
    for (coin in coins) {
        val count = cents / coin
        println("$count moeda(s) de R$ ${"%.2f".format(coin / 100.0)}")
        cents %= coin
    }
}
