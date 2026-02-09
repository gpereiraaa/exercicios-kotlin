fun main(){
    var numero = 5

    var contador = 0

    var fatorial = numero

    while (contador < numero){
        numero--
        fatorial = fatorial * numero

        contador++
    }
    println(fatorial)
}