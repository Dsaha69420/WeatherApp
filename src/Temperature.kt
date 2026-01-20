abstract class Temperature {
    //currentTemp is in Kelvin

    protected var kelvin: Double = 0.0

    abstract fun getValue(): Double
    abstract fun setValue(value: Double);

    fun getInKelvin(): Double = kelvin;
    fun getInCelsius(): Double = kelvin - 273.15;
    fun getInFahrenheit(): Double = (getInCelsius()* 9 / 5) + 32.0;





}

enum class TempUnit{
    CELSIUS, KELVIN, FAHRENHEIT
}