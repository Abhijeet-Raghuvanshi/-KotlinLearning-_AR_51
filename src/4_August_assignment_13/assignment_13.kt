package `4_August_assignment_13`

/**
 * @file : assignment_13.kt
 * @brief : This program helps to understand the concept of mutable and immutable list.
 * @author : Abhijeet Raghuvanshi(raghuvanshiabhijeet6@gmail.com)
 * @Copyright : -
 * @date : 28 Aug 2025
 */

/*
    Problem Statement (in brief) :
    ------------------------------

    1. Create a data class Student (name, age, company)
    2. Create an immutable list of 5 student names with data class
    3. Attempt to add a new name to the immutable list (explain why it fails).
    4. Create a mutable list of 5 student names.
    5. Perform the following on the mutable list:
        - Add 2 new names.
        - Update the name at index 1.
        - Remove a name by value.
        - Retrieve and print the name at index 2.
    6. Print the mutable list using:
        - a for loop
        - an iterator
*/
data class Student(val name: String, val age: Int, val company: String)

fun main()
{
    val immutableStudents = listOf(
        Student("Shubham", 20, "Microsoft"),
        Student("Abhijeet", 22, "AMD"),
        Student("Sahil", 24, "Apple"),
        Student("Kshitij", 20, "TCS"),
        Student("Manthan", 25 , "Google")
    )

    println("---------------------------------------")

    println("Immutable Student List : $immutableStudents")

    println("Immutable lists cannot be modified. Attempting to add will cause an error.")
    println("---------------------------------------")

    val mutableStudents = mutableListOf("Shubham", "Abhijeet", "Sahil", "Kshitij", "Manthan")
    println("Initial Mutable List : $mutableStudents")

    mutableStudents.add("Manish")
    mutableStudents.add("Priya")

    println("---------------------------------------")
    mutableStudents[1] = "Anshuman"
    mutableStudents.remove("Abhijeet")

    println("Name at index 2 : ${mutableStudents[2]}")
    println("After modinfications : $mutableStudents")

    println("---------------------------------------")
    println("Using for loop :")
    for(student in mutableStudents)
    {
        println(student)
    }

    println("---------------------------------------")
    println("Using iterator : ")
    val iterator = mutableStudents.iterator()
    while(iterator.hasNext())
    {
        println(iterator.next())
    }
}