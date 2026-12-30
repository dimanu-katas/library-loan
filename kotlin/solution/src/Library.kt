class Library {
    companion object {
        private const val LOAN_LIMIT: Int = 3
    }

    private var borrowedBooks = mutableMapOf<String, MutableSet<Book>>()

    fun checkBorrowedBooks(member: String): Set<Book> = borrowedBooks[member] ?: emptySet()

    fun borrow(book: Book, member: String) {
        ensureMemberIsWithinLoanLimit(member)
        book.borrow()
        registerBorrowedBook(member, book)
    }

    fun takeBack(book: Book, member: String) {
        if (book.isAvailable()) throw AvailableBookCannotBeReturned()
        val memberBooks = borrowedBooks[member]
        if (memberBooks.isNullOrEmpty()) throw OtherMemberCannotReturnABook()
        if (!memberBooks.contains(book)) throw OtherMemberCannotReturnABook()
        book.takeBack()
        memberBooks.remove(book)
    }

    private fun registerBorrowedBook(member: String, book: Book) {
        borrowedBooks.getOrPut(member) { mutableSetOf() }.add(book)
    }

    private fun ensureMemberIsWithinLoanLimit(member: String) {
        val borrowedBooks = borrowedBooks[member]
        if (borrowedBooks.isNullOrEmpty()) return
        if (borrowedBooks.size < LOAN_LIMIT) return
        throw LoanLimitExceeded()
    }
}

class LoanLimitExceeded : RuntimeException("You have reached the maximum limit of borrowed books: 3")
class AvailableBookCannotBeReturned : RuntimeException("Available books cannot be returned")
class OtherMemberCannotReturnABook : RuntimeException("Another member can't return a borrowed book")
