@Composable
fun Wizytowka(nazwa: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(16.dp)) {
        Text(text = "Szkoła: $nazwa", fontSize = 28.sp)
        Text(text = "Klasa: 2A", fontSize = 20.sp)
        Text(text = "Kierunek: technik informatyk, uczymy się programować.", fontSize = 14.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun WizytowkaPreview() {
    Wizytowka("Zespół Szkół nr 1")
}