fun main() {
    val game = createGame()
    runGame(game)
}

fun runGame(game: GameState) {
    var round = 0

    while (game.player.isAlive() && game.monsters.any { it.isAlive() }) {
        round++
        playRound(round, game.map, game.player, game.monsters)
    }

    if (game.player.isAlive()) {
        println("You won! 😊")
    } else {
        println("Game over!")
    }
}