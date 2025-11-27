import kotlin.random.Random
class NumberGuessingGame {
    private var targetNumber = 0
    private var attempts = 0
    private val maxAttempts = 7

    fun startGame() {
        targetNumber = Random.nextInt(1, 101)
        attempts = 0

        println("игра угадай число")
        println("Бот загадал число от 1 до 100. У тебя $maxAttempts попыток!")

        while (attempts < maxAttempts) {
            print("Твоя догадка: ")
            val guess = readLine()?.toIntOrNull()

            if (guess == null) {
                println("Пожалуйста, введите число!")
                continue
            }

            attempts++

            when {
                guess == targetNumber -> {
                    println("  Ты угадал число $targetNumber за $attempts попыток. :)")
                    return
                }
                guess < targetNumber -> println(" Загаданное число БОЛЬШЕ")
                else -> println(" Загаданное число МЕНЬШЕ")
            }

            println("Осталось попыток: ${maxAttempts - attempts}")
        }

        println(":( Ты проиграл! Загаданное число было: $targetNumber")
    }
}

fun main() {
    val game = NumberGuessingGame()

    while (true) {
        game.startGame()

        print("\nХочешь сыграть еще? (да/нет): ")
        val answer = readLine()?.lowercase()
        if (answer != "да" && answer != "д") {
            println("Спасибо за игру!")
            break
        }
    }
}
