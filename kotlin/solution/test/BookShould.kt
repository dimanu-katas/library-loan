import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class BookShould {
    @Test
    fun `be available`() {
        val book = Book(name = "Book")

        assertTrue { book.isAvailable() }
    }

    @Test
    fun `not be available`() {
        val book = Book(name = "Book")

        book.borrow()

        assertFalse { book.isAvailable() }
    }
}
