fun main(){
    val  listaPrecos = arrayOf(13.00, 14.98,15.77,16.77,7.6,2.6)

    val soma = listaPrecos.sum()

    val somaFormatada = String.format("%.2f", soma)

    println("O total da compra é R$$somaFormatada")
}