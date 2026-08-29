import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream
import kotlin.test.Test
import kotlin.test.assertEquals

class LibraryShould {
    companion object {
        @JvmStatic
        fun borrowedScenarios(): Stream<Arguments> = Stream.of(
            Arguments.of(setOf("Domain Driven Design")),
            Arguments.of(setOf("Domain Driven", "Clean Code")),
        )
    }

    private lateinit var library: Library

    @BeforeEach
    fun setUp(){
        library = Library()
    }

    @Test
    fun `show no borrowed books for new member`(){
        val newMember = "Alice"

        val borrowedBooks = library.checkBorrowedBooks(newMember)

        assertEquals(emptySet(), borrowedBooks)
    }

    @Test
    fun `allow to borrow an available book`(){
        val book = "Domain Driven Design"
        val member = "Alice"

        library.borrow(book, member)
    }

    @ParameterizedTest
    @MethodSource("borrowedScenarios")
    fun `show member's borrowed books`(booksToBorrow: Set<String>){
        val member = "Alice"

        booksToBorrow.forEach { book -> library.borrow(book, member) }

        assertEquals(booksToBorrow, library.checkBorrowedBooks(member))
    }
}