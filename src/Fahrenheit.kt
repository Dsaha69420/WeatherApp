class Fahrenheit(private var _currentTemp: Double) : Temperature(_currentTemp)  {

    override fun setCurrentTemperature(temp : Double){
      _currentTemp = (temp - 273.15) * 1.8 + 32
    }

    override fun getTemp() : Double{
        return (_currentTemp - 273.15) * 1.8 + 32
    }
}