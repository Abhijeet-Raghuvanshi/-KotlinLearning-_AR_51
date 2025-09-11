package `4_August_assignment_8`

/**
 * @file : assignment_8.kt
 * @brief : This program demonstrate how to access Bank Account details from this particular program.
 * @author : Abhijeet Raghuvanshi(raghuvanshiabhijeet6@gmail.com)
 * @Copyright : -
 * @date : 22 Aug 2025
 */

//Entry point function
fun main()
{
    do
    {
        var count = 10
        while (count >= 1)
        {
            println(count)
            count--
        }
        println("Restart Countdown? (Yes/No): ")
        val userInput = readLine()?.lowercase()
    } while (userInput == "yes")
}

