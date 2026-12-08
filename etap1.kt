val imie = "Ola"
var klasa = "2A"
val kierunek = "Technik informatyk"

fun godzinyRazem(godzinyTygodniowo: Int, tygodnie: Int): Int {
    return godzinyTygodniowo * tygodnie
}
fun main() {
    println("Imię: $imie")
    println("Klasa: $klasa")
    println("Kierunek: $kierunek")

    klasa = "2B"
    println("Nowa klasa: $klasa")

    println("Razem godzin: ${godzinyRazem(2, 8)}")
    println("Razem godzin: ${godzinyRazem(5, 10)}")
}