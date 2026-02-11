import model.ContaBancaria

fun main() {

//    val funcionario = Gerente()
//    funcionario.funcionario()


    val conta = ContaBancaria()

    conta.depositar(300.0)

    conta.consultarSaldo()
    conta.saque(200.0)
}









//val numeros = arrayOf(1,2,3,4,5)
//
//// É a soma dos valores do pares
//val somaDoDobroPares = numeros
//    // Aqui flitra e pega todos os numeros pares
//    .filter { numero -> numero % 2 == 0 }
//    // Aqui com o map a gente calcular o dobro desses numeros
//    .map { numero -> numero * 2 }
//    // E aqui a gente junta tudo em um valor só
//    .reduce { acumulador, numero -> acumulador + numero }
//
//println(somaDoDobroPares)