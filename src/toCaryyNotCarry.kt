fun main(){



   var N = readLine()!!.toInt()
   var hours = N/3600
    var minutes = (N % 3600)/60
  var seconds = N % 60


    println("$hours:$minutes:$seconds")

}
