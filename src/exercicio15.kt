fun main (){

    val idades = arrayOf(17,15,18,20,45,60,73,2,34,75,13,12,45,54,18)

    var contador = 0
    var maiores = 0
    while(contador < idades.size ){
        if (idades[contador] >= 18){
            maiores++
        }
        contador++
    }
    println("Dentro de um grupo de ${idades.size} pessoas $maiores são maiores de idade")
}