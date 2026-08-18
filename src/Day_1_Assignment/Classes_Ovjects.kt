package Day_1_Assignment

class Car(val brand: String, val model: String, val year: Int) {
    fun displayInfo(){
        println("This car is of $brand of  $model model, and launched in $year");
    }
}
data class Cars(val brand: String, val model: String, val year: Int)

fun main() {
    val car = Car("BMW" , "M4 Competition" , 2025)
    car.displayInfo()

   val c1 = Cars("BMW" , "M4 Competition" , 2025)
    val c2 = Cars("BMW" , "M4 Competition" , 2025)
    println(c1 == c2);
    val c3 = c1.copy(year = 2020)
    println(c3)

}