/*
	@file : student_info.kt
	@brief : Assignment 3 of minor project
	@author : Abhijeet Raghuvanshi (raghuvanshiabhijeet6@gmail.com)
	@date : 29 Jul 2025
	@copyright : -
*/

class Student (val name: String, val roll: Int, val marks: Int){
    fun calculateGrade(): Char {
        return when {
            marks >= 75 -> 'A'
            marks >= 50 -> 'B'
            else -> 'C'
        }
    }

    fun displayInfo() {
        println("Name: $name, Roll No: $roll, Marks: $marks, Grade: ${calculateGrade()}")
    }
}
fun main() {
    val student1 = Student("Alice", 1, 85)
    val student2 = Student("Bob", 2, 67)
    val student3 = Student("Charlie", 3, 45)

    student1.displayInfo()
    student2.displayInfo()
    student3.displayInfo()
}