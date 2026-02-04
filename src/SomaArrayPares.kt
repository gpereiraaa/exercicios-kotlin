fun main() {

    val lista = arrayOf(2,2,2,5,5,6,9)

    var soma = 0

    var contador = 0

    while (contador < lista.size) {
        var resto = lista[contador] % 2
        if (resto == 0) {
            soma = soma + lista[contador]

        }
        contador++
    }
    println(soma)
}