fun main() {
    val task = mutableListOf<Task>()

    println("Welcome To My To-Do App")
    while(true) {
        println("-----------------------")
        println("1. Add a task➕")
        println("2. View a task📖")
        println("3. Mark a task as done✅")
        println("4. Delete a task❌")
        println("5. Exit📫")
        println("-----------------------")
        print("Choose option: ")
        val option = readln()

        when(option) {
            "1" -> addTask(task)
            "2" -> viewTasks(task)
            "3" -> isDone(task)
            "4" -> deleteTask(task)
            "5" -> break
            else -> println("invalid input")
        }
    }
}

data class Task(val name: String, var isDone: Boolean = false)

fun addTask(task: MutableList<Task>) {
    print("enter task name: ")
    val name = readln()
    val newTask = Task(name)
    task.add(newTask)

    println("Task added successfully")
}

fun viewTasks(task: List<Task>) {
    if (task.isEmpty()) {
        println("no data")
        return
    }
    task.forEachIndexed { index, task -> println("${index + 1}. ${task.name} - ${ if (task.isDone) "✅" else "❌" } ") }
}

fun isDone(tasks: List<Task>) {
    print("enter task name: ")
    val taskName = readln()

    // "it." here refers to each element in the list
    tasks.forEach { if (it.name == taskName) it.isDone = true }

    println("well done for completing this task✌️")

}

fun deleteTask(tasks: MutableList<Task>) {
    tasks.forEachIndexed { index, task -> println("${index + 1}. ${task.name} - ${ if (task.isDone) "✅" else "❌" } ") }

    print("select to delete: ")
    val index = readln().toIntOrNull()

    if (tasks.isEmpty() || index !in 1..tasks.size || index == null) {
        println("no data found")
        return
    }
    tasks.removeAt(index - 1)
    println("task deleted successfully")
}