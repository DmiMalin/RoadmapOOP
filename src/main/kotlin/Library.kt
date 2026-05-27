import java.io.File

class Library {

    val sortedBooks: List<Book>
        get() = books.sorted()
    private val books = mutableListOf<Book>()
    private val bookTitlesFile = File("book_titles.txt")
    private val authorNamesFile = File("author_names.txt")
    private val bookTitles = bookTitlesFile.readText().trim().split(", ")
    private val authorNames = authorNamesFile.readText().trim().split(", ")

    fun chooseBook(maxPrice: Int, title: String, authorName: String): Book {
        for (book in books) {
            if (book.price <= maxPrice && book.title == title && book.author == authorName) {
                return book
            }
        }
        throw BookNotFoundException("По заданным параметрам книг не обнаружено")
    }

    private fun getRandomBook(): Book {
        val randomTitle = bookTitles.random()
        val randomPrice = (1..200).random()
        val randomAuthor = authorNames.random()
        return Book(randomTitle, randomPrice, randomAuthor)
    }

    init {
        repeat(1000) {
            books.add(getRandomBook())
        }
    }
}