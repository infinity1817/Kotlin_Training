package Day_1_Assignment

fun findUser(id:Int):String?{
    if(id == 1)return "Aarav"
    return null
}


fun main(){
    var str: String? = null;
//    val forced = str!!.length
//    println(forced);
    println(str?.length)
    str = "Nimish"
    println(str?.length)

    val ans: String? = findUser(1);
    println(ans?.let{"user Found"});
    val str2: String? = findUser(2);
    println(str2?.let{" user found"})



}

//Exception in thread "main" java.lang.NullPointerException Error when we try to print forced