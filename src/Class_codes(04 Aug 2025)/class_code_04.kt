/*
    file name : class_code_04
    brief : demonstration of functions in kotlin
    author : Abhijeet Raghuvanshi(raghuvanshiabhijeet6@gmail.com)
    copyright : -
    date : 04 Aug 2025
*/

fun main()
{
    printName()
    calcus(a = 2, b = 5)
    val getsum = calcus(a = 50, b = 90)
    println("Get sum from Fuction : $getsum")
}

//simple function definition
fun printName()
{
    println("SKY")
}

//function with arguments
fun calcus(a : Int, b : Int): Int {
    val sum = a + b
    println("Printing Sum : $sum")
    return sum
}