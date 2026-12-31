import org.junit.jupiter.api.assertThrows
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class LibraryShould {
    private val anyMember = "Alice"
    private val otherMember = "Bob"
    private val waitingMember = "Carol"

    private val library: Library = Library()

    @Test
    fun `show no borrowed books for new member`() {
        val borrowedBooks = library.checkBorrowedBooks(anyMember)

        assertEquals(emptySet(), borrowedBooks)
    }

    @Test
    fun `allow to borrow an available book`() {
        val book = BookExample.available()

        library.borrow(book, anyMember)

        assertEquals(setOf(book), library.checkBorrowedBooks(anyMember))
    }

    @Test
    fun `show all books borrowed by a member`() {
        val firstBook = BookExample.available("DDD")
        val secondBook = BookExample.available("Clean Code")

        library.borrow(firstBook, anyMember)
        library.borrow(secondBook, anyMember)

        assertEquals(setOf(firstBook, secondBook), library.checkBorrowedBooks(anyMember))
    }

    @Test
    fun `make borrowed book unavailable`() {
        val book = BookExample.available()

        library.borrow(book, anyMember)

        assertFalse(book.isAvailable())
    }

    @Test
    fun `reject borrow request when book is already borrowed`() {
        val book = BookExample.available()

        library.borrow(book, anyMember)

        assertThrows<BookIsNotAvailable> { library.borrow(book, otherMember) }
    }

    @Test
    fun `keep previous borrower after other member tried to borrow their book`() {
        val book = BookExample.available()
        library.borrow(book, anyMember)

        assertThrows<BookIsNotAvailable> { library.borrow(book, otherMember) }
        assertEquals(setOf(book), library.checkBorrowedBooks(anyMember))
    }

    @Test
    fun `allow to borrow up to three books to the same member`() {
        val firstBook = BookExample.available("DDD")
        val secondBook = BookExample.available("Clean Code")
        val thirdBook = BookExample.available("XP Explained")

        library.borrow(firstBook, anyMember)
        library.borrow(secondBook, anyMember)
        library.borrow(thirdBook, anyMember)

        assertEquals(setOf(firstBook, secondBook, thirdBook), library.checkBorrowedBooks(anyMember))
    }

    @Test
    fun `reject borrow request when member exceeds loan limit`() {
        val borrowedBooks = setOf(BookExample.available(), BookExample.available(), BookExample.available())
        borrowedBooks.forEach { library.borrow(it, anyMember) }
        val bookToBorrow = BookExample.available()

        assertThrows<LoanLimitExceeded> { library.borrow(bookToBorrow, anyMember) }
    }

    @Test
    fun `keep book available when member exceeded loan limit`() {
        val borrowedBooks = setOf(BookExample.available(), BookExample.available(), BookExample.available())
        borrowedBooks.forEach { library.borrow(it, anyMember) }
        val bookToBorrow = BookExample.available()

        assertThrows<LoanLimitExceeded> { library.borrow(bookToBorrow, anyMember) }
        assertTrue(bookToBorrow.isAvailable())
    }

    @Test
    fun `reject returning a book that is not borrowed`() {
        val book = BookExample.available()

        assertThrows<AvailableBookCannotBeReturnedOrReserved> { library.takeBack(book, anyMember) }
    }

    @Test
    fun `reject returning a book by other member that is not the borrower`() {
        val book = BookExample.available()
        library.borrow(book, anyMember)

        assertThrows<OtherMemberCannotReturnABook> { library.takeBack(book, otherMember) }
    }

    @Test
    fun `reject returning a book by other member that is not the borrower even if it has borrowed books`() {
        val book = BookExample.available()
        library.borrow(book, anyMember)
        library.borrow(BookExample.available(), otherMember)

        assertThrows<OtherMemberCannotReturnABook> { library.takeBack(book, otherMember) }
    }

    @Test
    fun `allow to return borrowed book`() {
        val book = BookExample.available()
        library.borrow(book, anyMember)

        library.takeBack(book, anyMember)

        assertTrue(book.isAvailable())
    }

    @Test
    fun `remove returned book from member borrowed books`() {
        val book = BookExample.available()
        library.borrow(book, anyMember)

        library.takeBack(book, anyMember)

        assertEquals(emptySet(), library.checkBorrowedBooks(anyMember))
    }

    @Test
    fun `rejects reserving an available book`() {
        val book = BookExample.available()

        assertThrows<AvailableBookCannotBeReturnedOrReserved> { library.reserve(book, anyMember) }
    }

    @Test
    fun `rejects reserving a book borrowed by the same member`() {
        val book = BookExample.available()
        library.borrow(book, anyMember)

        assertThrows<BookIsBorrowedByMember> { library.reserve(book, anyMember) }
    }

    @Test
    fun `keep returned book available for member who reserved it`() {
        val book = BookExample.available()
        library.borrow(book, anyMember)
        library.reserve(book, waitingMember)

        library.takeBack(book, anyMember)

        assertThrows<BookReservedForOtherMember> { library.borrow(book, otherMember) }
    }

    @Test
    fun `allows member with reserved book to borrow it once it is returned`() {
        val book = BookExample.available()
        library.borrow(book, anyMember)
        library.reserve(book, waitingMember)

        library.takeBack(book, anyMember)
        library.borrow(book, waitingMember)

        assertEquals(setOf(book), library.checkBorrowedBooks(waitingMember))
    }

    @Test
    fun `allows any member to borrow a reserved book that was borrowed and returned`() {
        val book = BookExample.available()
        library.borrow(book, anyMember)
        library.reserve(book, waitingMember)
        library.takeBack(book, anyMember)
        library.borrow(book, waitingMember)

        library.takeBack(book, waitingMember)
        library.borrow(book, otherMember)

        assertEquals(setOf(book), library.checkBorrowedBooks(otherMember))
    }

    @Test
    fun `keep reservation after other member tried to reserve the same book`() {
        val book = BookExample.available()
        library.borrow(book, anyMember)
        library.reserve(book, waitingMember)

        assertThrows<BookAlreadyReserved> { library.reserve(book, otherMember) }
        library.takeBack(book, anyMember)
        library.borrow(book, waitingMember)

        assertEquals(setOf(book), library.checkBorrowedBooks(waitingMember))
    }

    @Test
    fun `keep reservation after waiting member tried to borrow reserved book before it is returned`() {
        val book = BookExample.available()
        library.borrow(book, anyMember)
        library.reserve(book, waitingMember)

        assertThrows<BookIsNotAvailable> { library.borrow(book, waitingMember) }

        library.takeBack(book, anyMember)
        assertThrows<BookReservedForOtherMember> { library.borrow(book, otherMember) }
    }
}
