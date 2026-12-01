package homework

class NoTomatoException : IllegalStateException("Зрелых плодов нет")

class TomatoBush(private val variety: String? = null) {
    private var successes: Int = 0
    private val ripes: MutableList<Tomato> = mutableListOf()
    fun water(can: WateringCan): Unit {
        try {
            can.pour()
        } catch {e: EmptyWateringCanException) {
            return
        }
        successes += 1
        if (successes % 3 == 0) {
            ripes.add(Tomato(variety))
        }
    }
    fun peek(): Tomato? = ripes.firstOrNull()
    fun harvest(): Tomato {
        return ripes.removeFirstOrNull() ?: noTomato()
    }
    private fun noTomato(): Nothing = throw NoTomatoException()
}
