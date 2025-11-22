fun main() {
    val n = readLine()!!.toInt()
    val numbers = MutableList(n) { readLine()!!.toInt() }

    val evens = numbers.filter { it % 2 == 0 }.sorted()
    val odds = numbers.filter { it % 2 != 0 }.sortedDescending()

    for (num in evens + odds) {
        println(num)
    }
}
