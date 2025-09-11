package `4_August_assignment_6`

/**
 * @file : assignment_6.kt
 * @brief : This program demonstrate how to access Bank Account details from this particular program.
 * @author : Abhijeet Raghuvanshi(raghuvanshiabhijeet6@gmail.com)
 * @Copyright : -
 * @date : 22 Aug 2025
 */

// Class that hold account details
open class BankAccount(
    public val accountHolderName: String,
    internal val bankName: String,
    private var balance: Double
) {
    // Protected function (can be accessed by subclass)
    protected fun showBalance(): Double {
        return balance
    }
}

// Subclass
class SavingsAccount(
    accountHolderName: String,
    bankName: String,
    balance: Double
) : BankAccount(accountHolderName, bankName, balance) {

    //function to display the account details
    fun displayAccountDetails() {
        println("Account Holder: $accountHolderName")
        println("Bank Name: $bankName")
        println("Balance: ${showBalance()}")
    }
}

// Entry point function
fun main() {
    val savingsAccount = SavingsAccount("Abhijeet", "HDFC Bank", 5000.0)
    savingsAccount.displayAccountDetails()
}