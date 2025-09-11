package `4_August_assignment_10`

/**
 * @file : assignment_9.kt
 * @brief : In this program we :
 *          1. Create a class Person with name and age using a primary constructor.
 *          2. Add a secondary constructor that takes only name and sets a default age.
 *          3. Print the values in the init block.
 *
 * @author : Abhijeet Raghuvanshi(raghuvanshiabhijeet6@gmail.com)
 * @Copyright : -
 * @date : 22 Aug 2025
 */


class Person(val name: String, val age: Int)
{
    constructor(name: String) : this(name,18)
    init {
        println("Person Created -> Name : $name, Age : $age")
    }
}

fun main()
{
    val person1 = Person("Shubham", 19)
    val person2 = Person("Abhi")
}

