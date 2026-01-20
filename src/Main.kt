fun main() {
    val temp: Temperature = Celsius(26.0);
    val format  = String.format("%.2f", temp.getTemp())

    println("Current temperature in Celsius is:  ${format}")
}