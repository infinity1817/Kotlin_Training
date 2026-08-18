package Day_1_Assignment
    fun main() {
        val name = "Nimish Yadav"
        val age = 21
        val height = 1.74
        val student = false
//        println("The name $name is $age years old and height is $height and is $student")



        // swap values
        var a  = 20
        var b = 10

        a = b.also { b = a }
        println(a)
        println(b)

    }


// If we try to reassign the val it shows error that val can't be reassigned