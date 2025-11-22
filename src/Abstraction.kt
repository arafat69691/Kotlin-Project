abstract class animal {
    abstract fun bark()
}
class Dog : animal(){
    override fun bark(){
        println("Geow")
    }
}
class Cat : animal(){
    override fun bark() {
        println("Meow")
    }
}
class Bird : animal(){
    override fun bark(){
        println("Pee Pee")
    }
}
fun main(){
    val obj = Bird()
    obj.bark()
}
