import model.ContaBancaria

fun main() {

    val conta = ContaBancaria()

    conta.depositar(300.0)

    conta.consultarSaldo()
    conta.saque(200.0)
}

