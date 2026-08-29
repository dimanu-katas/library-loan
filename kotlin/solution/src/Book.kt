class Book(private val name: String) {
    private var isAvailable: Boolean = true

    fun isAvailable(): Boolean = isAvailable
    fun borrow(){
        isAvailable = false
    }
}