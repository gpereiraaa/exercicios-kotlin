package model

class Gerente: Funcionario() {

    override fun funcionario() {
        salario += (salario * 20 / 100)
        println("O funcionario $nome tem o salário de R$$salario")
    }

}