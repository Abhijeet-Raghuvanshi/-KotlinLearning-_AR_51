package `4_August_assignment_7`

/**
 * @file : assignment_7.kt
 * @brief : This program will take the exam score and tell how well you scored in exam.
 * @author : Abhijeet Raghuvanshi(raghuvanshiabhijeet6@gmail.com)
 * @Copyright : -
 * @date : 22 Aug 2025
 */

//Function to check score and return string
fun checkResult(score: Int): String
{
    return if(score > 90)
    {
        "Excellent"
    }

    else if(score in 75..90)
    {
        "Good"
    }

    else if(score in 50..74)
    {
        "Pass"
    }

    else
    {
        "Fail"
    }
}

//Entry Point Function
fun main()
{
    val scores = listOf(95, 82, 68, 45)

    for(s in scores)
    {
        println("Score: $s -> Result: ${checkResult(s)}")
    }
}