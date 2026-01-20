class Kelvin (value: Double): Temperature() {
    init {
        setValue(value)
    }

    override fun getValue():Double {
        return kelvin
    }

    override fun setValue(value:Double){
        kelvin = value
    }
}