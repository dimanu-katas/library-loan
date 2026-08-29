import kotlin.test.Test
import kotlin.test.assertTrue

class BookShould {
    @Test
    fun `be available`(){
        val book = Book(name = "Book")

        assertTrue { book.isAvailable() }
    }
}