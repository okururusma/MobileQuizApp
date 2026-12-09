// Лабораторная работа №3, вариант 9. Анализ банковских транзакций.
fun calculateTotalBalance(transactions: List<Double>): Double = transactions.sum()

fun findLargeTransactions(transactions: List<Double>, limit: Double): Int =
    transactions.count { amount -> amount > limit }

fun main() {
    val transactions = listOf(1500.0, -200.0, 50000.0, -1200.5, 300.0, -50.0)
    val limit = 10000.0

    for (amount in transactions) {
        val category = if (amount > 0) "Доход" else "Расход"
        println("$amount — $category")
    }

    println("Итоговый баланс: ${calculateTotalBalance(transactions)}")
    println("Операций выше $limit: ${findLargeTransactions(transactions, limit)}")
}
