class Library {
    private var borrowedBooks = mutableMapOf<String, MutableSet<Book>>()

    fun checkBorrowedBooks(member: String): Set<Book> {
        return borrowedBooks[member] ?: emptySet()
    }

    fun borrow(book: Book, member: String) {
        book.borrow()
        borrowedBooks.getOrPut(member) { mutableSetOf() }.add(book)
    }
}