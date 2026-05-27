fun main() {
    val library = Library()
//    try {
//        library.chooseBook(145, "«Шепот древних рун»", "Элина Вартовская")
//    } catch (e: BookNotFoundException) {
//        println("По заданным параметрам книг не обнаружено")
//    }
//    println("Конец программы")
    library.sortedBooks.forEach { println(it) }
}