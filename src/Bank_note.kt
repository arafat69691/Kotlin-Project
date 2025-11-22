fun main(){
   r()
}
fun r(){
    val money = readLine()!!.toInt()
    val x = listOf(100,50,20,10,5,2,1)
    var value = money

    for (i in x){
        var count = value/i
        println("$count nota(s) de R\$ $i,00")

        value %= i
    }
}