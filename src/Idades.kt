fun main() {

    val idade = -8

    if (idade >= 0 && idade < 12)
        println("A pessoa com a idade de $idade anos é uma criança")
    else if (idade >= 12 && idade <= 17)
        println("A pessoa com a idade de $idade anos é adolescente")
    else if (idade >= 18 && idade <= 59)
        println("A pessoa com a idade de $idade anos é Adulto")
    else if (idade >= 60)
        println("A pessoa com a idade de $idade anos é idoso")
    else
        println("Idade inválida")
}