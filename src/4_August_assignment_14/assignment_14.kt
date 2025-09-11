package `4_August_assignment_14`

/**
 * @file : assignment_14.kt
 * @brief : This program helps to understand the concept of mutable set and operations in it.
 * @author : Abhijeet Raghuvanshi(raghuvanshiabhijeet6@gmail.com)
 * @Copyright : -
 * @date : 28 Aug 2025
 */

/*
    Problem Statement (in brief) :
    -------------------------------

    1. Create a mutable set with duplicate numbers.
    2. Attempt to add an element to the mutable set.
    3. Add 2 new elements.
    4. Update an existing element (simulate by removing old and adding new).
    5. Remove an element.
    6. Retrieve and print all elements.
    7. Print the mutable set using:
        - a for loop
        - an iterator
*/


fun main()
{
    val numbers = mutableSetOf(1, 2, 3, 4, 5, 5)
    println("Initial Set (duplicates removed automatically) : $numbers")

    println("---------------------------------------")

    numbers.add(6)
    println("After adding 6 : $numbers")

    println("---------------------------------------")

    numbers.add(7)
    numbers.add(8)
    println("After adding 7 and 8: $numbers")

    println("---------------------------------------")

    if(numbers.contains(3))
    {
        numbers.remove(3)
        numbers.add(30)
    }
    println("After updating 3 -> 30 : $numbers")

    println("---------------------------------------")

    numbers.remove(2)
    println("After revoing 2 : $numbers")

    println("---------------------------------------")

    println("All elements in the set : $numbers")

    println("---------------------------------------")

    println("Using for loop : ")
    for(num in numbers)
    {
        println(num)
    }

    println("---------------------------------------")

    println("Using Iterator : ")
    val iterator = numbers.iterator()

    while (iterator.hasNext())
    {
        println(iterator.next())
    }
}