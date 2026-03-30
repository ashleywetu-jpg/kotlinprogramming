open class Animal{
    var age = 2
    var gender = "Female"

}

open class Horse{
    fun movement(){
        println("Horse is galloping")
    }

}
class Dog{
    fun bark(){
        println("Woof!! woof!!")
    }

}

fun main() {

    var a = Animal()

    var h = Horse()

    var d = Dog()

}