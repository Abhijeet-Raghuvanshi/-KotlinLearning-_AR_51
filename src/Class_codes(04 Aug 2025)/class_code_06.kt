/*
    file name : class_code_06
    brief : demonstration of Lamda functions in kotlin
    author : Abhijeet Raghuvanshi(raghuvanshiabhijeet6@gmail.com)
    copyright : -
    date : 04 Aug 2025
*/

fun main()
{
    val getsum2 = Sum(a = 100, b = 200)
    println("Printing Sum : $getsum2")
}

fun Sum(a : Int, b : Int): (Int, Int) -> Int {
    val sum2 = { a: Int, b: Int -> a + b }
    return sum2
}