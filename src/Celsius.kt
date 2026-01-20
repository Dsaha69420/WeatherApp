class Celsius(value: Double) : Temperature() {

    init {
        setValue(value)
    }

    override fun getValue(): Double {
        return getInCelsius()
    }

    override fun setValue(value: Double) {
        kelvin = value + 273.15
    }
}