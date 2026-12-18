class BankAccount(val accountID: String, var balance: Double) {

    constructor() : this("DEFAULT-000", 0.0)

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("Deposited $amount -> New balance: $balance")
        }
    }

    fun withdraw(amount: Double) {
        if (amount <= balance) {
            balance -= amount
            println("Withdrew $amount -> New balance: $balance")
        } else {
            println("Error: Insufficient balance to withdraw $amount")
        }
    }
}

fun main() {
    val acc = BankAccount("ACC-101", 1000.0)
    println("Account ${acc.accountID} created with balance: ${acc.balance}")
    acc.deposit(500.0)
    acc.withdraw(400.0)
    acc.withdraw(2000.0)
}
