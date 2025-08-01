/*
	@file : car_details.kt
	@brief : Assignment 4 of minor project
	@author : Abhijeet Raghuvanshi (raghuvanshiabhijeet6@gmail.com)
	@date : 29 Jul 2025
	@copyright : -
*/

class Car(
    var make: String,
    var model: String,
    var year: Int,
    var mileage: Double
) {
    fun details() {
        println("Car Details:")
        println("Make: $make")
        println("Model: $model")
        println("Year: $year")
        println("Mileage: $mileage km")
    }

    fun drive(miles: Double) {
        mileage += miles
        println("Driven for $miles km.")
    }
}
fun main() {
    val car = Car("Toyota", "Corolla", 2020, 35000.0)

    car.details()
    car.drive(150.0)
    car.details()

}