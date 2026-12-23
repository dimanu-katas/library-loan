class Book(private val name: String) {
    private var isAvailable: Boolean = true

    fun isAvailable(): Boolean = isAvailable
    fun borrow(){
        if (!isAvailable) {
            throw BookIsNotAvailable(name)
        }
        isAvailable = false
    }

    override fun toString(): String {
        return "Book(name=$name, isAvailable=$isAvailable)"
    }
}


class BookIsNotAvailable(
    bookName: String,
) : RuntimeException("Book $bookName is not available")