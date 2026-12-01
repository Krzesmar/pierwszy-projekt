fun average(scores: IntArray): Double {
    require(scores.isNotEmpty()) { "Puste dane" }
    var sum = 0
    for (score in scores) {
        sum += score
    }
    return sum.toDouble() / scores.size
}
fun maxWindowSum(scores: IntArray, k: Int): Int {
    require(k >= 1 && k <= scores.size) { "Niepoprawne k" }
    var sum = 0
    for (i in 0 until k) sum += scores[i]
    var best = sum
    for (i in k until scores.size) {
        // TODO: usun scores[i - k] i dodaj scores[i]
        best = maxOf(best, sum)
    }
    return best
}



fun main() {
    Kotlin - struktura pliku Main.kt:

    fun main() {
        tests()
        // tutaj tablica i wyswietlenie raportu
    }
}
