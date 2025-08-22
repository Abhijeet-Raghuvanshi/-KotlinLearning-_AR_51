/*
    file name : class_code_07
    brief : demonstration of Classes and Objects in kotlin
    author : Abhijeet Raghuvanshi(raghuvanshiabhijeet6@gmail.com)
    copyright : -
    date : 04 Aug 2025
*/

fun main()
{
    val employee_01 = Employee()
    employee_01.name = "Sahil"
    employee_01.department = "IT"

    val employee_02 = Employee()
    employee_02.name = "Shubham"
    employee_02.department = "IT"

    val manager_01 = Manager("Manager one", "IT")
    val manager_02 = Manager("Manager two", "IT")

    println(employee_01 == employee_02)
    println(manager_01 == manager_02)
    println(manager_01)
    println(employee_01)
}

//data class Manager(val name : String, val dept : String)

class Employee
{
    var name : String = "SKY"
    var department : String = "IT"
}