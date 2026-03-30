fun main() {
    var firstname = "John"
    var lastname  = "Wekesa"
    var language  = "Kortlin"

    println(firstname[1])

    println(lastname.uppercase())
    println(firstname.lowercase())

    //string concatenation- Joining strings

    println(firstname + lastname)
    println(firstname + " " +lastname)

    //String interpolation
    println("My full name is $firstname $lastname. Im learning $language")

}
