fun main() {

    val lista = arrayOf(1,4,2,3,4,5,23)

    var soma = 0

    var contador = 0

    while (contador < lista.size) {
        soma = soma + lista[contador]

        contador++
    }
    println(soma)
}
