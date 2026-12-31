class Library {
    companion object {
        private const val LOAN_LIMIT: Int = 3
    }

    private var borrowedBooks = mutableMapOf<String, MutableSet<Book>>()
    private var reservations = mutableMapOf<Book, String>()

    fun checkBorrowedBooks(member: String): Set<Book> = borrowedBooks[member]?.toSet() ?: emptySet()

    fun borrow(book: Book, member: String) {
        ensureMemberIsWithinLoanLimit(member)
        ensureBookIsNotReservedForOtherMember(book, member)
        registerBorrowedBook(member, book)
        cleanReservations(book)
    }

    fun takeBack(book: Book, member: String) {
        ensureBookIsBorrowed(book)
        val memberBorrowedBooks = ensureBookBelongsToMember(member, book)
        registerReturnedBook(book, memberBorrowedBooks)
    }

    fun reserve(book: Book, member: String) {
        ensureBookIsBorrowed(book)
        ensureMemberHasNotBorrowedTheBook(member, book)
        ensureBookIsNotReservedByOtherMember(book)
        registerReservation(book, member)
    }

    private fun registerReservation(book: Book, member: String) {
        reservations[book] = member
    }

    private fun cleanReservations(book: Book) {
        reservations.remove(book)
    }

    private fun ensureBookIsNotReservedByOtherMember(book: Book) {
        if (book in reservations) throw BookAlreadyReserved()
    }

    private fun ensureMemberHasNotBorrowedTheBook(member: String, book: Book) {
        if (hasBorrowed(member, book)) throw BookIsBorrowedByMember()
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
        if (book.isAvailable()) throw AvailableBookCannotBeReturnedOrReserved()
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
class AvailableBookCannotBeReturnedOrReserved : RuntimeException("Available books cannot be returned or reserved")
class OtherMemberCannotReturnABook : RuntimeException("Another member can't return a borrowed book")
class BookIsBorrowedByMember : RuntimeException("Book is already borrowed by this member")
class BookReservedForOtherMember : RuntimeException("Book is already reserved by other member")
class BookAlreadyReserved : RuntimeException("Book is already reserved by this member")
