package Day_1_Assignment

class student(val name:String, val marks:Int ,val email:String?){
    fun print(){
        println("$name is $marks")
        println("email is ${email?:"No email available"} ")
    }
}