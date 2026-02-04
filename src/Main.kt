fun main() {

    val numeros = arrayOf(2,5,60,7,90)

    val pares = numeros.filter { numero ->
        numero % 2 == 0
    }

    println(pares)
}