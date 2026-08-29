class Library {
    private var borrowedBooks = mutableMapOf<String, MutableSet<String>>()

    fun checkBorrowedBooks(member: String): Set<String> {
        return borrowedBooks[member] ?: emptySet<String>()
    }

    fun borrow(book: String, member: String) {
        borrowedBooks.getOrPut(member) { mutableSetOf() }.add(book)
    }
}