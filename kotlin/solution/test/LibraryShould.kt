import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream
import kotlin.test.Test
import kotlin.test.assertEquals

class LibraryShould {
    companion object {
        private const val ANY_MEMBER = "Alice"
        private const val ANY_BOOK = "Domain Driven Design"
        private const val OTHER_BOOK = "Clean Code"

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
    fun `show member's borrowed books`(booksToBorrow: Set<String>){

        booksToBorrow.forEach { book -> library.borrow(book, ANY_MEMBER) }

        assertEquals(booksToBorrow, library.checkBorrowedBooks(ANY_MEMBER))
    }
}