import kotlin.test.Test
import kotlin.test.assertEquals

class LibraryShould {

    @Test
    fun `show no borrowed books for new member`(){
        val newMember = "Alice"
        val library = Library()

        val borrowedBooks = library.checkBorrowedBooks(newMember)

        assertEquals(0, borrowedBooks)
    }
}