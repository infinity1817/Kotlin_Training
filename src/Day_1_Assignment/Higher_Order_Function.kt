package Day_1_Assignment


fun operation(x: Int, y: Int , operate:(Int,Int)->Int): Int {
    return operate(x, y)
}

fun main(){
val sum = operation(2, 2, { x, y -> x + y })
    println(sum)
    val difference = operation(2, 2, { x, y -> x - y })
    println(difference)

    val marks = listOf(45,67,89,32,91,58,76)
    val fl = marks.filter{

        it>50
    }
    println(fl)
    val percentage = marks.map{(1.0*it*100)%100}
    println(percentage)

    val total = marks.reduce{a, b->a+b}
    println(total)
    val lambda: (Int) -> Boolean = { it > 40 }
    val lmbda = marks.filter{lambda(it)}
    println(lmbda)
}