fun main (){

    for (numero in 1 .. 100) {
        var multiplo3 = numero % 3

        var multiplo5 = numero % 5

        if(multiplo5 == 0 && multiplo3 == 0){
            println("$numero é BatataQuente")
        }else if(multiplo5 == 0 ){
            println("$numero é Quente")
        }else if(multiplo3 == 0){
            println("$numero é Batata")
        } else {
        }
    }
}