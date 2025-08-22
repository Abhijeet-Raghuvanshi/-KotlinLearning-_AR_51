/*
    file name : class_code_02
    brief : demonstration of conditional statements in kotlin
    author : Abhijeet Raghuvanshi(raghuvanshiabhijeet6@gmail.com)
    copyright : -
    date : 04 Aug 2025
*/

fun main(){
    val iage = 51

    //If else conditions
    if (iage > 18 && iage < 60)
    {
        println("Adult")
    }

    else if(iage > 13 && iage < 18)
    {
        println("Teen or Teenager")
    }
    else if(iage <= 7)
    {
        println("Child")
    }
    else
    {
        println("Senior Citizen")
    }

    //While condition
   val inum = 51
    while (inum > 50)
    {
        println("Number is greater than 50")
        break
    }

    //do while condition
    var inum1 = 1

    do{
        println(inum1)
    } while(inum <= 10)
}