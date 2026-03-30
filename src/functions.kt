fun main() {

    //Standard Library Functions - Already Exist

    var result = Math.max(45, 80)
    println(result)

    school()
    add()
    student("Ashley", 19)
    student("Amal",20)

}

//User-Defined Functions
fun school (){
    println("E-mobilis is a coding school")
}

fun add(){
    println(6 + 7)
}

fun student(name:String , age :Int){
    println("My name is $name. I am $age years old")
}



