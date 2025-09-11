package `4_August_assignment_9`

/**
 * @file : assignment_9.kt
 * @brief : This program able to store and display the information about a book, its author and its price
 * @author : Abhijeet Raghuvanshi(raghuvanshiabhijeet6@gmail.com)
 * @Copyright : -
 * @date : 22 Aug 2025
 */

//Class to store book details
data class Book(val title: String, val author: String, val price: Double)

//Class to store the mutable list of our book records
class Library {
    private val books = mutableListOf<Book>()

    //Function to add book
    fun addBook(book: Book) {
        books.add(book)
    }

    //Function to display books
    fun displayBooks() {
        for (book in books) {
            println("Title: ${book.title}, Author: ${book.author}, Price: ${book.price}")
        }
    }
}

//Entry point function
fun main() {
    val library = Library()
    library.addBook(Book("Kotlin Basics", "Alice", 299.00))
    library.addBook(Book("Advanced Kotlin", "Bob", 499.00))
    library.addBook(Book("Kotlin for Android", "Charlie", 399.00))

    //Calling display function
    library.displayBooks()
}
