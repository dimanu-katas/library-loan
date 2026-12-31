class Library {
    companion object {
        private const val LOAN_LIMIT: Int = 3
    }

    private var borrowedBooks = mutableMapOf<String, MutableSet<Book>>()
    private var reservations = mutableMapOf<Book, String>()

    fun checkBorrowedBooks(member: String): Set<Book> = borrowedBooks[member] ?: emptySet()

    fun borrow(book: Book, member: String) {
        ensureMemberIsWithinLoanLimit(member)
        ensureBookIsNotReservedForOtherMember(book, member)
        registerBorrowedBookAndCleanReservations(member, book)
    }

    fun takeBack(book: Book, member: String) {
        ensureBookIsBorrowed(book)
        val memberBooks = ensureBookBelongsToMember(member, book)
        registerReturnedBook(book, memberBooks)
    }

    fun reserve(book: Book, member: String) {
        if (book.isAvailable()) throw AvailableBookCannotBeReserved()
        if (hasBorrowed(member, book)) throw BookIsBorrowedByMember()
        if (book in reservations) throw BookAlreadyReserved()
        reservations[book] = member
    }

    private fun ensureBookIsNotReservedForOtherMember(book: Book, member: String) {
        val waitingMember = reservations[book] ?: return
        if (waitingMember != member) throw BookReservedForOtherMember()
    }
    private fun registerReturnedBook(book: Book, memberBooks: MutableSet<Book>) {
        book.takeBack()
        memberBooks.remove(book)
    }

    private fun ensureBookBelongsToMember(member: String, book: Book): MutableSet<Book> {
        if (hasBorrowed(member, book)) return borrowedBooks[member]!!
        throw OtherMemberCannotReturnABook()
    }

    private fun hasBorrowed(member: String, book: Book): Boolean = borrowedBooks[member]?.contains(book) ?: false

    private fun ensureBookIsBorrowed(book: Book) {
        if (book.isAvailable()) throw AvailableBookCannotBeReturned()
    }

    private fun registerBorrowedBookAndCleanReservations(member: String, book: Book) {
        book.borrow()
        reservations.remove(book)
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
class AvailableBookCannotBeReserved : RuntimeException("Available books cannot be reserved")
class BookIsBorrowedByMember : RuntimeException("Book is already borrowed by this member")
class BookReservedForOtherMember : RuntimeException("Book is already reserved by other member")
class BookAlreadyReserved : RuntimeException("Book is already borrowed by this member")
