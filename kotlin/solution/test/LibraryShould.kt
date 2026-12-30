import org.junit.jupiter.api.assertThrows
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

class LibraryShould {
    private val anyMember = "Alice"
    private val otherMember = "Bob"
    private val anyBook = Book("Domain Driven Design")
    private val otherBook = Book("Clean Code")

    private val library: Library = Library()

    @Test
    fun `show no borrowed books for new member`(){
        val borrowedBooks = library.checkBorrowedBooks(anyMember)

        assertEquals(emptySet(), borrowedBooks)
    }

    @Test
    fun `allow to borrow an available book`(){
        library.borrow(anyBook, anyMember)
    }

    @Test
    fun `show member's borrowed books`(){
        val booksToBorrow = setOf(anyBook, otherBook)
        booksToBorrow.forEach { book -> library.borrow(book, anyMember) }

        assertEquals(booksToBorrow, library.checkBorrowedBooks(anyMember))
    }

    @Test
    fun `make borrowed book not available`(){
        library.borrow(anyBook, anyMember)

        assertFalse { anyBook.isAvailable() }
    }

    @Test
    fun `reject borrow request when book is already borrowed`(){
        library.borrow(anyBook, anyMember)

        assertThrows<BookIsNotAvailable> { library.borrow(anyBook, otherMember) }
    }

        assertThrows<BookIsNotAvailable> { library.borrow(ANY_BOOK, OTHER_MEMBER) }

    }
}