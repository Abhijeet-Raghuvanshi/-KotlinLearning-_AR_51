/*
    file name : class_code_05
    brief : demonstration of functions in kotlin
    author : Abhijeet Raghuvanshi(raghuvanshiabhijeet6@gmail.com)
    copyright : -
    date : 04 Aug 2025
*/

fun main()
{
    val getnum = EOnum(num = 22)
    println("Number is : $getnum")

}

fun EOnum(num : Int): Int {
    if(num % 2 == 0)
    {
        println("Number is even")
        return num
    }
    else
    {
        println("Number is odd")
        return num
    }
}