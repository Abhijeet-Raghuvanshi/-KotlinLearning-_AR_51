/*
	@file : string_length.kt
	@brief : Assignment 2 of minor project
	@author : Abhijeet Raghuvanshi (raghuvanshiabhijeet6@gmail.com)
	@date : 29 Jul 2025
	@copyright : -
*/

fun printLength(str: String?) {
    if (str != null) {
        println("Length of string: ${str.length}")
    } else {
        println("String is null")
    }
}

fun main() {
    val str1: String? = "Kotlin"
    val str2: String? = null

    printLength(str1)
    printLength(str2)
}