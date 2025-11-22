fun main(args: Array<String>) {
   val x : Int = 10
    println(x.plus(10))
    println(x.isEven())
}
fun Int.isEven() : Boolean{
    return this % 2 == 0
}