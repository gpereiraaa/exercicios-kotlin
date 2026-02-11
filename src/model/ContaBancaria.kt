package model

open class ContaBancaria {

    val nomeTitular = "Gustavo Pereira"
    private var saldoPrivate = 45.0


    fun consultarSaldo() {
        println("\nSeu saldo atual é de: R$$saldoPrivate")
    }

    fun depositar(dinheiro: Double) {
        saldoPrivate += dinheiro
        println("\nApós o deposito de R$$dinheiro, seu saldo atual é de: R$$saldoPrivate")
    }

    fun saque(valor: Double) {
        saldoPrivate -= valor
        println("\nApós o saque de R$$valor, seu saldo atual é de: R$$saldoPrivate")
    }
}