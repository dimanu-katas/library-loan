import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

class LibraryShould {
    companion object {
        private const val ANY_MEMBER = "Alice"
        private const val OTHER_MEMBER = "Bob"
        private val ANY_BOOK = Book("Domain Driven Design")
        private val OTHER_BOOK = Book("Clean Code")

        @JvmStatic
        fun borrowedScenarios(): Stream<Arguments> = Stream.of(
            Arguments.of(setOf(ANY_BOOK)),
            Arguments.of(setOf(ANY_BOOK, OTHER_BOOK)),
        )
    }

    private lateinit var library: Library

    @BeforeEach
    fun setUp(){
        library = Library()
    }

    @Test
    fun `show no borrowed books for new member`(){
        val borrowedBooks = library.checkBorrowedBooks(ANY_MEMBER)

        assertEquals(emptySet(), borrowedBooks)
    }

    @Test
    fun `allow to borrow an available book`(){
        library.borrow(ANY_BOOK, ANY_MEMBER)
    }

    @ParameterizedTest
    @MethodSource("borrowedScenarios")
    fun `show member's borrowed books`(booksToBorrow: Set<Book>){

        booksToBorrow.forEach { book -> library.borrow(book, ANY_MEMBER) }

        assertEquals(booksToBorrow, library.checkBorrowedBooks(ANY_MEMBER))
    }

    @Test
    fun `show borrowed book as not available`(){
        library.borrow(ANY_BOOK, ANY_MEMBER)

        assertFalse { ANY_BOOK.isAvailable() }
    }

    @Test
    fun `not allow to borrow a borrowed book`(){
        library.borrow(ANY_BOOK, ANY_MEMBER)

        assertThrows<BookIsNotAvailable> { library.borrow(ANY_BOOK, OTHER_MEMBER) }

    }

    @Test
    fun `keep previous borrower when book is already borrowed`(){
        library.borrow(ANY_BOOK, ANY_MEMBER)

        assertThrows<BookIsNotAvailable> { library.borrow(ANY_BOOK, OTHER_MEMBER) }

        assertEquals(setOf(ANY_BOOK), library.checkBorrowedBooks(ANY_MEMBER))
        assertEquals(emptySet(), library.checkBorrowedBooks(OTHER_MEMBER))
    }
}