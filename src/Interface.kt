interface interfaceVal{
    val info : String
}
interface interfaceFun{
    fun interfaceFun()
}
class Test : interfaceVal,interfaceFun{
    override val info = "This is testing Info!"
    override fun interfaceFun(){
        println(info)
    }

}
fun main(){
    val obj = Test()
    obj.interfaceFun()
}
