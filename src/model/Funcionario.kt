package model

open class Funcionario() {
   var nome = "Gustavo"

  var salario = 3000.0

    open fun funcionario(){
        println("O funcionario $nome tem o salário de R$$salario")
    }
}