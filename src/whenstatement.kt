import javax.swing.DefaultListSelectionModel

fun main() {

    var day = 5

    var dayofweek = when(day){
       1-> "Monday"
       2 -> " Tuesday"
       3 -> "Wednesday"
       4 -> "Thursday"
       5 -> "Friday"
       6 -> "Sartuday "
       7 -> "Sunday"
    else -> "Invalid day of the week "
    }
println("Today is $dayofweek")




}