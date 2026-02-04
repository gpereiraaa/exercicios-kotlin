fun main() {

    val lista = arrayOf(2,5,60,7,90)

    var maior = 0

    var contador = 0

    while (contador < lista.size) {
        if (lista[contador]  > maior) {
            maior = lista[contador]

        }
        contador++
    }
    println(maior)
}