fun playRound(
    round: Int,
    map: GameMap,
    player: Player,
    monsters: MutableList<Monster>
) {
    println("--- Round $round ---")

    printMap(map, player, monsters)
    printPlayerStatus(player)
    printMonsterStatus(monsters)

    printRandomOgureMessage(player)
    applyWyvernPoison(player)

    playerTurn(map, player, monsters)
    monstersTurn(map, player, monsters)

    monsters.removeAll { !it.isAlive() }
}