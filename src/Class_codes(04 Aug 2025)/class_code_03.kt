/*
    file name : class_code_03
    brief : demonstration of loops in kotlin
    author : Abhijeet Raghuvanshi(raghuvanshiabhijeet6@gmail.com)
    copyright : -
    date : 04 Aug 2025
*/

fun main(){
    var num = 51
    //straight for loop
    for (le in 1..51)
    {
        println(le)
    }

    //reverse for loop
    for(le in 51 downTo 1)
    {
        println(le)
    }

    //for loop with using steps
    for (le in 1..10 step 3)
    {
        println(le)
    }

    //for loop with continue
    for(le in 0..10 step 2)
    {
        if(le == 6) continue
        println(le)
    }
}