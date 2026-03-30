fun main() {

    var employee1 = Employee("John Wekesa", "MD",67)
    println(employee1.fullname)
    var employee2 = Employee("Katon Milambo", "Director", 19)
    println(employee2.position)
    var employee3 = Employee("Sharon Ingisa", "Secretary", 45)
    println(employee3.age)
}


class Employee(var fullname:String, var position:String, var age: Int){


}