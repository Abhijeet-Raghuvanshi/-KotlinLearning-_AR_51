package `4_August_assignment_12`

import kotlin.math.E

/**
 * @file : assignment_12.kt
 * @brief : This program helps to understand the concept of primary constructor and secondary constructor.
 * @author : Abhijeet Raghuvanshi(raghuvanshiabhijeet6@gmail.com)
 * @Copyright : -
 * @date : 28 Aug 2025
 */

/*
    Problem Statement (in brief) :
    ------------------------------

    1. Create a class called Person
    2. Use a primary constructor with the following parameters:
            - name (String)
            - age (Int)
    3. Add an init block that prints a welcome message with the name.
    4. Create a function displayInfo() that prints the person’s name and age.
    5. Create a class called Employee & Use a primary constructor with:
            - name (String)
            - employeeId (Int)
    6. Add a secondary constructor that takes only the name, and assigns default employeeId (e.g., 0).
    7. Add a function showDetails() that prints employee name and ID.
    8. Create a class called Car & Create a secondary constructor that initializes the following
       properties:
            - model (String)
            - year (Int)
    9. The class should also contain a primary constructor with only the model.
    10. Use an init block to print when a car object is created.
    11. In your main() function: Create and print details for:
            - One Person object
            - Two Employee objects (one using primary and one using secondary constructor)
            - Two Car objects (one using primary and one using secondary constructor)


*/

class Person(val name : String, val age : Int)
{
    init
    {
        println("Welcome, $name!!")
    }

    fun displayInfo()
    {
        println("Person -> Name : $name, Age : $age")
    }
}

class Employee(val name: String, val employeeId : Int)
{
    constructor(name : String) : this(name, 0)

    fun showDetails()
    {
        println("Employee -> Name : $name, ID : $employeeId")
    }
}

class Car(val model : String)
{
    var year : Int = 0

    init
    {
        println("Car object created -> Model : $model")
    }

    constructor(model : String, year : Int) : this(model)
    {
        this.year = year
    }

    fun showCarDetails()
    {
        println("Car -> Model : $model, Year : $year")
    }
}

fun main()
{
    val person = Person("Shubham", 20)
    person.displayInfo()

    println("---------------------------------------")

    val emp1 = Employee("Kshitij", 101)
    val emp2 = Employee("Sahil")

    emp1.showDetails()
    emp2.showDetails()

    println("---------------------------------------")

    val car1 = Car("Tesla")
    val car2 = Car("BMW", 2023)

    car1.showCarDetails()
    car2.showCarDetails()
}