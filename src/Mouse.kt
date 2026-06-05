
private var CheeseAmount = 0

class Mouse(_name:String="Jerry"): Animal(_name) {

    override fun makeASound() {
        squeak()
    }

    private fun squeak() {
        println("$animalName said squeak!")
    }

    fun StealCheese(x: Int) {
        CheeseAmount += x
    }

    fun EatCheese() {
        CheeseAmount -= 1
    }
}