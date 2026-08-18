package Day_1_Assignment

fun isEven(a:Int): Boolean {
    return (a%2 ==0);
}
fun main(){
    fun calc(a: Double, b: Double): Double  = a*b
    println(calc(1.0,2.0))

    fun printInvoice(item:String ="Cocoa" ,quantity:Int = 2 , price: Double = 200.0){
        println("$item $quantity $price")

    }

    printInvoice();
    printInvoice("Dark Chocolate" , 5, 5343.3)

    for(i in 1..10){
      if(isEven(i)){
          println(i)
      }
    }





}