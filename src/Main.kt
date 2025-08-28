fun main (args: Array<String>) {
    println("Hello World!")

    val temperature = Temperature()

    println("Current Temperature is: ${temperature.getTemp(type = TempType.CEL)}")

}