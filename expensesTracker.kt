fun main() {
    val expenses = mutableListOf<Expense>()
    while(true) {
        println("### Expenses Tracker ###")
        println("1. Add new expenses")
        println("2. View expenses")
        println("3. View expenses by category")
        println("4. View Total expenses")
        println("5. Delete expenses")
        println("6. Exit")
        print("Choose your choice: ")
        val choice = readln()

        when(choice) {
            "1" -> addExpenses(expenses = expenses)
            "2" -> viewExpenses(expenses = expenses)
            "3" -> viewExpensesByCategory(expenses = expenses)
            "4" -> viewTotalExpenses(expenses = expenses)
            "5" -> deleteExpenses(expenses)
            "6" -> break
            else -> println("Invalid choice")
        }
    }
}

data class Expense(val category: String, val amount: Double, val date: String)

fun addExpenses(expenses: MutableList<Expense>){
    print("Enter category: ")
    val category = readln()

    print("Enter amount: ")
    val amount = readln().toDoubleOrNull()?: 0.0

    print("Enter date (14/10/2025): ")
    val date = readln()

    val newExpenses = Expense(category, amount, date)

    expenses.add(newExpenses)
    println("expenses added successfully")
}

fun viewExpenses(expenses: List<Expense>) {
    if(expenses.isEmpty()) {
        println("No data found!!!")
        return
    }
    expenses.forEachIndexed { index, exp -> println("${index + 1}. ${exp.category} - ₵${exp.amount} on ${exp.date}") }
}

fun viewExpensesByCategory(expenses: List<Expense>) {
    if(expenses.isEmpty()) {
        println("No data found!!!")
        return // this return exit the main function not the lambda function
    }else{
        print("enter category: ")
        val category = readln()

//        filter for all categories in the expenses list
//        Here, "it" refers to each element in the list (each category in expenses list)
        val filteredCategory = expenses.filter { it.category.equals(category, ignoreCase = true)  }

        if(filteredCategory.isEmpty()) {
            println("$category, is not a valid category in our records")
        }else {
            filteredCategory.forEachIndexed { index, exp -> println("${index + 1}. ${exp.category} - ₵${exp.amount} on ${exp.date}") }
        }
    }
}

fun viewTotalExpenses(expenses: List<Expense>) {
    if(expenses.isEmpty()) {
        println("No data found!!!")
        return // this "return" exit the main function not the lambda function
    }
    val total = expenses.sumOf { it.amount }
    println("Total expenses spent: ₵$total")
}

fun deleteExpenses(expenses: MutableList<Expense>) {
    if(expenses.isEmpty()) {
        println("No data found!!!")
        return // this "return" exit the main function not the lambda function
    }
    expenses.forEachIndexed { index, exp -> println("${index + 1}. ${exp.category} - ₵${exp.amount} on ${exp.date}") }
    print("which one do you want to delete?: ")
    val choice = readln().toIntOrNull()

//    "expenses.indices" gets all the index of the elements in the collection(list)

    if (choice == null || choice !in 1..expenses.size) {
        println("invalid input!")
        return // return is used here to stop this function if we get into the if statement
    }

    // "removeAt deletes an element at the specified index of a collection(list)"
    expenses.removeAt(choice - 1)
}