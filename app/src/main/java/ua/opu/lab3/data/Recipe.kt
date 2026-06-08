package ua.opu.lab3.data

data class Recipe(
    val id: Int = 0,
    val name: String = "",
    val ingredients: String = "",
    val instructions: String = "",
    val cookingTimeMinutes: Int = 0,
    val difficulty: Difficulty = Difficulty.EASY
)

enum class Difficulty {
    EASY, MEDIUM, HARD;

    fun toDisplayString(): String = when (this) {
        EASY -> "Легко"
        MEDIUM -> "Середньо"
        HARD -> "Складно"
    }
}