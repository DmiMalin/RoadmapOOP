
data class Book(
    val title: String,
    val price: Int,
    val author: String
) : Comparable<Book> {

    override fun compareTo(other: Book): Int {
        if (price > other.price) return -1
        if (price < other.price) return 1
        else return 0
    }
}