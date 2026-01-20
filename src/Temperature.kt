abstract class Temperature(private var currentTemp: Double) {

   open fun getTemp() : Double{
        return currentTemp
    }

    open fun setCurrentTemperature(temp: Double) {
       currentTemp = temp
    }
}

