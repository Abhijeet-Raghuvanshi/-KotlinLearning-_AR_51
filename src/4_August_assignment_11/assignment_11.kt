package `4_August_assignment_11`

/**
 * @file : assignment_11.kt
 * @brief : In this program we :
 *          1. Use a primary constructor with the following parameters:
 *               name (String)
 *               age (Int)
 *          2. Add an init block that prints a welcome message with the name.
 *          3. Create a function displayInfo() that prints the person’s name and age
 *
 * @author : Abhijeet Raghuvanshi(raghuvanshiabhijeet6@gmail.com)
 * @Copyright : -
 * @date : 28 Aug 2025
 */

class Person(val name: String, val age: Int)
{
    init
    {
        println("Welcome, $name!")
    }

    fun displayInfo()
    {
        println("Name : $name, Age : $age")
    }
}

fun main()
{
    val person1 = Person("Shubham", 19)
    person1.displayInfo()

    val person2 = Person("Kshitij", 20)
    person2.displayInfo()
}
