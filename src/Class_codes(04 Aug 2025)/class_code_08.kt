import Employee

/*
    file name : class_code_08
    brief : demonstration of constructor in kotlin
    author : Abhijeet Raghuvanshi(raghuvanshiabhijeet6@gmail.com)
    copyright : -
    date : 04 Aug 2025
*/

fun main()
{
    var employee = Employee(name = "Abhi", age = 19)
}

data class Manager(val name : String, val dept : String)

class Employee(val name: String, age : Int)
{
    init{
        println("Object created")
    }
     //init block -> priamry constructor -> secondary constructor

    fun printConstructorParameter()
    {
        println(name)
    }
}
