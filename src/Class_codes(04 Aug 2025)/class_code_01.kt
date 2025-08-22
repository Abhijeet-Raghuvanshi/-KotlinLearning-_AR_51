/*
    file name : class_code_01
    brief : demonstration of uses of access specifier in kotlin
    author : Abhijeet Raghuvanshi(raghuvanshiabhijeet6@gmail.com)
    copyright : -
    date : 04 Aug 2025
*/

fun main() {
    lateinit var name : String
    name = "SKY"
    val student = Student()
    println(name)
}

class Student{
    private var marks: Int = 51
    public var name: String = "Sky"
    open protected val city = "Pune"
    internal val age = 19

}
