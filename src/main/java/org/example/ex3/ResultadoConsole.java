package org.example.ex3;

public class ResultadoConsole implements ResultadoDaCompra {
    @Override
    public void exibir(double total) {
        System.out.println("Total da compra: R$ " + total);
    }
}

