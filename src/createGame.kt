data class GameState(
    val map: GameMap,
    val player: Player,
    val monsters: MutableList<Monster>
)

fun createGame(): GameState {
    val map = GameMap(15, 10)
    map.generateRandomMaze()
    placeRandomChests(map, 3)

    val player = Player(
        health = 10,
        attack = 3,
        defense = 2,
        speed = 2,
        posX = 1,
        posY = 1
    )

    val occupied = mutableListOf(1 to 1)
    val monsters = mutableListOf<Monster>()

    addMonster("Goblin", map, occupied, monsters)
    addMonster("Kobold", map, occupied, monsters)
    addMonster("Wywern", map, occupied, monsters)

    return GameState(map, player, monsters)
}

private fun addMonster(
    name: String,
    map: GameMap,
    occupied: MutableList<Pair<Int, Int>>,
    monsters: MutableList<Monster>
) {
    val position = findRandomEmptyCell(map, occupied)
    occupied.add(position)

    monsters.add(
        Monster.createByName(
            name = name,
            posX = position.first,
            posY = position.second
        )
    )
}