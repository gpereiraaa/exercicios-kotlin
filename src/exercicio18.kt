import model.Produto

fun main(){
    
    val produto2 = Produto("Mouse",30.0f)
    val produto3 = Produto("Notebook",1000.0f)

    val listaProdutos = listOf(
        Produto("Teclado",100.0f),
        produto2,
        produto3)

    val produtoMaisCaro: Produto = listaProdutos.reduce {
        maisCaro, produto ->
        if (produto.preco > maisCaro.preco)
            produto
        else
            maisCaro
    }

    println(produtoMaisCaro.nome)
}