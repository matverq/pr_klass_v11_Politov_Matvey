fun main() {
    try{
    val birds= arrayOfNulls<Bird>(3)
    println("Введите данные для трех птиц")
    for(i in 0..2) {
        println("\nПтица №${i+1}:")
        birds[i]=Bird(
            readLine()?:"Неизвестно",
            readLine()?.toDoubleOrNull() ?: 0.0,
            readLine()?.toDoubleOrNull() ?: 0.0,
            )
    }
    println("\n---Проверка и вывод---")
    for(bird in birds) {
        if(bird != null && bird.flightSpeed >0 && bird.wingSpan > 0) {
            bird.displayInfo()
            println("Время полета на 100км ${"%.2f".format(bird.calculateFlightTime(100.0))} часов")
            println("Индекс маневренности ${"%.2f".format(bird.getManevrIndex())}")
        }
        else {
            println("Введено неверное значение")
            break
        }
    }
    }
    catch (E: Exception) {
        println("Введено неверное значение")
    }
}