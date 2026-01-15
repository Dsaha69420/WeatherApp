class Temperature(private var currentTemp: Double) {
    //currentTemp is in Kelvin

    fun getTempInCelsius() = currentTemp - 273.15
    fun getTempInFahrenheit() = (getTempInCelsius() * 9/5.0) + 32
    fun getTempInKelvin() = currentTemp

    fun setCurrentTemperature(temp: Double,unit: TempUnit) {
        currentTemp = if(unit == TempUnit.KELVIN)
            temp
        else if(unit == TempUnit.CELSIUS)
          temp + 273.15
        else (temp - 32) * 5/9.0 + 273.15


    }
}

enum class TempUnit{
    CELSIUS, KELVIN, FAHRENHEIT
}