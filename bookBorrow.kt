fun main() {

    val books = mutableListOf<Book>()

    println("---------------------------------------------------")
    println("### Welcome To Book Borrowing Management System ###")
    while (true) {
        println("---------------------------------------------------")
        println("1. Add a book➕")
        println("2. View all available books📖")
        println("3. Search for a book🔎")
        println("4. Mark a book as borrowed✅")
        println("5. Delete a book❌")
        println("0. Exit📫")
        println("---------------------------------------------------")
        print("Choose option: ")
        val option = readln()

        when(option) {
            "1" -> addBook(books)
            "2" -> viewAllBooks(books)
            "3" -> searchBook(books)
            "4" -> isBorrowed(books)
            "5" -> deleteBook(books)
            "0" -> break
        }
    }
}

data class Book(val title: String, val author: String, var isBorrowed: Boolean = false)

fun addBook(book: MutableList<Book>) {
    print("enter book title: ")
    val title = readln().lowercase()
    print("enter author's name: ")
    val author = readln().lowercase()

    val newBook = Book(title = title, author = author)
    book.add(newBook)
    println("---------------------------------------------------")
    println("Book added successfully")
}

fun viewAllBooks(books: List<Book>) {
    println("---------------------------------------------------")
    if (books.isEmpty()) {
        println("no data")
        return
    }
    books.forEach {
        println("Title: ${it.title}\nAuthor Name: ${it.author}\nStatus: ${if(!it.isBorrowed) "available" else "not available"}\n")
    }
}

fun searchBook(books: List<Book>) {
    print("enter book title or author name: ")
    val userInput = readln().lowercase()

    if (books.isEmpty()) {
        println("no data")
        return
    }

    books.forEach { book ->
        if (userInput == book.author || userInput == book.title) {
            println("Title: ${book.title}\nAuthor Name: ${book.author}\nStatus: ${if(!book.isBorrowed) "available" else "not available"}\n")
        }
    }
}

fun isBorrowed(books: MutableList<Book>) {

    while (true) {
        println("1. Enter book title")
        println("2. View all books")
        print("choose choice: ")
        val choice = readln()

        when(choice) {
            "1" -> {
                print("Enter book title: ")
                val title = readln()
                books.forEach { if (it.title.equals(title)) if(!it.isBorrowed) it.isBorrowed = true else it.isBorrowed = false }
                println("status changed")
            }
            "0" -> break
        }
    }
}

fun deleteBook(books: MutableList<Book>) {

    if (books.isEmpty()) {
        println("no data")
        return
    }

    books.forEachIndexed { index, book ->
        println("${index + 1}. Title: ${book.title}\n   Author${book.author}\n   Status: ${book.isBorrowed}\n")
    }

    print("which one do you want to delete?: ")
    val index = readln().toIntOrNull()

    if (index == null || index !in 1..books.size) {
        println("invalid input")
        return
    }

    books.removeAt(index = index - 1)

    println("book deleted successfully")
}