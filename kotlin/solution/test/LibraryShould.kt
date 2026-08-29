import kotlin.test.Test
import kotlin.test.assertEquals

class LibraryShould {

    @Test
    fun `show no borrowed books for new member`(){
        val newMember = "Alice"
        val library = Library()

        val borrowedBooks = library.checkBorrowedBooks(newMember)

        assertEquals(emptySet(), borrowedBooks)
    }

    @Test
    fun `allow to borrow an available book`(){
        val book = "Domain Driven Design"
        val member = "Alice"
        val library = Library()

        library.borrow(book, member)

        assertEquals(setOf(book), library.checkBorrowedBooks(member))
    }
}