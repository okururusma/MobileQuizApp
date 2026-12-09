// Лабораторная №4, вариант 9. Экопарк / Зоопарк.
interface Feedable {
    fun getFoodRation(): Double // кг в сутки
}

abstract class Animal(val name: String, private val ageYears: Int, weight: Double) : Feedable {
    var weightKg = weight
        set(value) {
            require(value.isFinite() && value > 0) { "Вес должен быть положительным" }
            field = value
        }

    init {
        require(name.isNotBlank() && ageYears >= 0)
        weightKg = weight
    }

    // Условные границы возраста для учебного примера.
    val ageCategory: String
        get() = when {
            ageYears < 2 -> "детёныш"
            ageYears < 10 -> "взрослый"
            else -> "старый"
        }
}

class Predator(name: String, age: Int, weight: Double, val meatType: String, private val dailyKg: Double) :
    Animal(name, age, weight) {
    init {
        require(meatType.isNotBlank() && dailyKg.isFinite() && dailyKg > 0)
    }

    override fun getFoodRation() = dailyKg
}

class Herbivore(name: String, age: Int, weight: Double, val vegetationType: String) :
    Animal(name, age, weight) {
    init {
        require(vegetationType.isNotBlank())
    }

    override fun getFoodRation() = weightKg * 0.05
}

class Bird(name: String, age: Int, weight: Double, val wingspanM: Double, val flightHeightM: Double) :
    Animal(name, age, weight) {
    init {
        require(wingspanM.isFinite() && wingspanM > 0 && flightHeightM.isFinite() && flightHeightM >= 0)
    }

    override fun getFoodRation() = weightKg * 0.10
}

fun main() {
    val animals: List<Animal> = listOf(
        Predator("Тигр Амур", 7, 180.0, "говядина", 6.0),
        Herbivore("Олень Лучик", 1, 40.0, "трава"),
        Bird("Орёл Ветер", 12, 5.0, 2.1, 1500.0)
    )

    for (animal in animals) {
        println("${animal.name} — ${animal.ageCategory}, рацион: ${animal.getFoodRation()} кг в сутки")
    }
}
