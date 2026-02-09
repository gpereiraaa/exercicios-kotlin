fun main() {
    val lista = arrayOf(1,2,3,4,5,6,7,8,9,10)

    var contador = 0
    var listaImpar = mutableListOf(0)
    listaImpar.remove(0)
    while (contador < lista.size) {
        val divisao = lista[contador] % 2

        if (divisao == 1) {
            listaImpar.add(lista[contador])
        }
        contador++
    }
    println(listaImpar)
}