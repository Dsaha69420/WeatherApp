class Fahrenheit(value: Double) : Temperature() {

    init {
        setValue(value)
    }

    override fun getValue(): Double {
        return getInFahrenheit()
    }

    override fun setValue(value: Double) {
        kelvin = (value - 32) * 5 / 9 + 273.15
    }
}
