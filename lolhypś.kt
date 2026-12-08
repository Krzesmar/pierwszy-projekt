// Funkcja obliczająca łączną liczbę godzin zajęć (Polecenie 2)
fun obliczLacznaLiczbeGodzin(godzinyWTygodniu: Int, liczbaTygodni: Int): Int {
    return godzinyWTygodniu * liczbaTygodni
}

fun main() {
    // Dane ucznia z użyciem val (niemodyfikowalne) oraz var (modyfikowalne) (Polecenie 1)
    val imieLubPseudonim: String = "Alex"
    val kierunekKsztalcenia: String = "Technik programista"
    var klasa: String = "2TP"

    println("=== PREZENTACJA UCZNIA ===")
    println("Uczeń: $imieLubPseudonim")
    println("Klasa: $klasa")
    println("Kierunek kształcenia: $kierunekKsztalcenia")

    // Przykład aktualizacji zmiennej var (np. po promocji do następnej klasy)
    klasa = "3TP"
    println("Klasa w kolejnym roku szkolnym: $klasa")
    println()

    // Dwa wywołania funkcji dla różnych zestawów danych (Polecenie 2)
    println("=== KALKULATOR GODZIN ZAJĘĆ ===")
    val zestaw1Godziny = 4
    val zestaw1Tygodnie = 4
    val wynik1 = obliczLacznaLiczbeGodzin(zestaw1Godziny, zestaw1Tygodnie)
    println("Zestaw 1 ($zestaw1Godziny godz./tydz. przez $zestaw1Tygodnie tyg.): $wynik1 godzin")

    val zestaw2Godziny = 6
    val zestaw2Tygodnie = 15
    val wynik2 = obliczLacznaLiczbeGodzin(zestaw2Godziny, zestaw2Tygodnie)
    println("Zestaw 2 ($zestaw2Godziny godz./tydz. przez $zestaw2Tygodnie tyg.): $wynik2 godzin")
}