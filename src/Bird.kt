class Bird (val name: String,
            var flightSpeed: Double,
            var wingSpan: Double){
    // функция 1: информация о птице
    fun displayInfo() {
        println("Птица: $name, Скорость: $flightSpeed км/ч, Размах крыльев: $wingSpan м")
    }
    // функция 2: время полета на заданную дистанцию
    fun calculateFlightTime(distance: Double): Double {
        return if (flightSpeed >0) distance/flightSpeed else 0.0
    }
    // функция 3: индекс маневренности
    fun getManevrIndex():Double = (flightSpeed*wingSpan)/10

}