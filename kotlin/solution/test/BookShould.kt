import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class BookShould {
    @Test
    fun `be available by default`() {
        val book = Book(name = "Book")

        assertTrue(book.isAvailable())
    }

    @Test
    fun `be unavailable after borrowing it`() {
        val book = Book(name = "Book")

        book.borrow()

        assertFalse(book.isAvailable())
    }

    @Test
    fun `be available after taking it back`() {
        val book = Book(name = "Book")
        book.borrow()

        book.takeBack()

        assertTrue(book.isAvailable())
    }
}
