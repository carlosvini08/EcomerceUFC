package modelo.carrinho;

import modelo.produto.Produto;

/**
 * Classe que representa um item no carrinho de compras (quantidade + produto)
 */
public class CarrinhoItem {

    private int quantidade;
    private Produto produto;

    public CarrinhoItem() {
    }

    public CarrinhoItem(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    /**
     * Subtotal do item (preço do produto x quantidade)
     *
     * @return
     */
    public double getSubtotal() {
        return (produto == null || produto.getPreco() == null) ? 0 : produto.getPreco() * quantidade;
    }

}
