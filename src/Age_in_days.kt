fun main(){
    val x = readLine()!!.toInt() // 400
    var year = 0

    year = x/365 // 1
    println("$year ano(s)") // 1
    year = x%365 // 400%365 = 35
        var p = year  // p = 35
        year = year/30 // 2
        println("$year mes(es)")
        year =p%30 // 11


        println("$year dia(s)")

}