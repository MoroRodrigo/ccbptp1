package org.example.ex3;

public class Checkout {
    private final CarrinhoDeCompras carrinho;
    private final ResultadoDaCompra saida;

    public Checkout(CarrinhoDeCompras carrinho, ResultadoDaCompra saida) {
        this.carrinho = carrinho;
        this.saida = saida;
    }

    public void finalizarCompra() {
        double total = carrinho.calcularTotal();
        saida.exibir(total);
    }
}

