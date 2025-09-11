package `4_August_assignment_15`

/**
 * @file : assignment_14.kt
 * @brief : This program helps to understand the concept of mutable and immutable maps.
 * @author : Abhijeet Raghuvanshi(raghuvanshiabhijeet6@gmail.com)
 * @Copyright : -
 * @date : 28 Aug 2025
 */

/*
    Problem Statement :
    --------------------

    1. Create an immutable map of 3 countries and capitals.
    2. Attempt to add an entry to the immutable map (explain failure).
    3. Create a mutable map for same (country, capital) and perform:
        - Add 2 new entries.
        - Update the capital of an existing country.
        - Remove an entry.
        - Retrieve and print the capital of a country.
    4. Print the mutable map using:
        - a for loop over entries
        - an iterator over entries
*/


fun main()
{
    val countries = mapOf(
        "India" to "New Delhi",
        "Japan" to "Tokyo",
        "France" to "Paris"
    )

    println("Immutable map : $countries")
    println("----------------------------------------------------------------------------------------------")

    println("Immutable maps in kotlin cannot be modified. Attempting to add will cause a compilation error.")
    val mutableCountries = mutableMapOf(
        "India" to "New Dellhi",
        "Japan" to "Tokyo",
        "France" to "Paris"
    )
    println("Initial Mutable Map : $mutableCountries")
    mutableCountries["USA"] = "Washington DC"
    mutableCountries["Germany"] = "Berlin"

    println("----------------------------------------------------------------------------------------------")

    println("After adding USA & Germany : $mutableCountries")
    mutableCountries["India"] = "Delhi"
    println("After removing France: $mutableCountries")

    println("----------------------------------------------------------------------------------------------")
    val capitalOfJapan = mutableCountries["Japan"]
    println("Capital of Japan: $capitalOfJapan")

    println("----------------------------------------------------------------------------------------------")
    println("Using for loop : ")
    for((country, capital) in mutableCountries)
    {
        println("$country -> $capital")
    }

    println("----------------------------------------------------------------------------------------------")
    println("Using iterator : ")
    val iterator = mutableCountries.entries.iterator()

    while(iterator.hasNext())
    {
        val entry = iterator.next()

        println("${entry.key} -> ${entry.value}")
    }
}