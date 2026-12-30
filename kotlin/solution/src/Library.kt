class Library {
    companion object {
        private const val LOAN_LIMIT: Int = 3
    }

    private var borrowedBooks = mutableMapOf<String, MutableSet<Book>>()

    fun checkBorrowedBooks(member: String): Set<Book> = borrowedBooks[member] ?: emptySet()

    fun borrow(book: Book, member: String) {
        ensureMemberIsWithinLoanLimit(member)
        registerBorrowedBook(member, book)
    }

    fun takeBack(book: Book, member: String) {
        ensureBookIsBorrowed(book)
        val memberBooks = ensureBookBelongsToMember(member, book)
        registerReturnedBook(book, memberBooks)
    }

    private fun registerReturnedBook(book: Book, memberBooks: MutableSet<Book>) {
        book.takeBack()
        memberBooks.remove(book)
    }

    private fun ensureBookBelongsToMember(member: String, book: Book): MutableSet<Book> {
        val memberBooks = borrowedBooks[member]
        if (memberBooks.isNullOrEmpty() || !memberBooks.contains(book)) throw OtherMemberCannotReturnABook()
        return memberBooks
    }

    private fun ensureBookIsBorrowed(book: Book) {
        if (book.isAvailable()) throw AvailableBookCannotBeReturned()
    }

    private fun registerBorrowedBook(member: String, book: Book) {
        book.borrow()
        borrowedBooks.getOrPut(member) { mutableSetOf() }.add(book)
    }

    private fun ensureMemberIsWithinLoanLimit(member: String) {
        val borrowedBooks = borrowedBooks[member]
        if (borrowedBooks.isNullOrEmpty() || borrowedBooks.size < LOAN_LIMIT) return
        throw LoanLimitExceeded()
    }
}

class LoanLimitExceeded : RuntimeException("You have reached the maximum limit of borrowed books: 3")
class AvailableBookCannotBeReturned : RuntimeException("Available books cannot be returned")
class OtherMemberCannotReturnABook : RuntimeException("Another member can't return a borrowed book")
