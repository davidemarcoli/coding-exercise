import java.io.File

val input = File("./input.txt").readText().trim().split("\n")
val minAmount = 0
val maxAmount = 99
val tuples = input.map { line ->
    val direction = line[0]
    val amount = line.substring(1).toInt()
    direction to amount
}
var dial = 50
var zeroCount = 0
tuples.forEach { tuple ->
    when (tuple.first) {
        'R' -> {
            dial += tuple.second
            while (dial > maxAmount) {
                dial -= maxAmount + 1
            }
        }
        'L' -> {
            dial -= tuple.second
            while (dial < minAmount) {
                dial += maxAmount + 1
            }
        }
    }
    if (dial == 0) {
        zeroCount++
    }
    println(dial)
}
println("Zero Count: $zeroCount")