class Student {

    var name = ""
    var roll = 0
    var subject = ""
    var dept = ""
    var address = ""
    fun display(){
        println("Student name is $name .\n Roll is $roll. \n His Subkect is $subject. His department is $dept. He is from $address")
    }


}
fun add(){
    println("This is testing version")
}
fun main() {
    val st1 = Student()
    st1.name = "Yeasin"
    st1.display()
}