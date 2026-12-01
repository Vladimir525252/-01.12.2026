package homework

class EmptyWateringCanException : IllegalStateException("Лейка пуста")

class WateringCan(private val capacity: Int = 2) {
    init {
        require(capacity > 0)
    }
    var ost: Int = capacity
    fun pour(): Unit {
        if (ost == 0) throw EmptyWateringCanException()
        ost -= 1
    }
    fun refill(): Unit {
        ost = capacity
    }
}
