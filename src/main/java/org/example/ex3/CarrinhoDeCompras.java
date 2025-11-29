package org.example.ex3;

public class CarrinhoDeCompras {
    private final List<Item> itens = new ArrayList<>();

    public void adicionarItem(String nome, double preco, int quantidade) {
        itens.add(new Item(nome, preco, quantidade));
    }

    public double calcularTotal() {
        return itens.stream()
                .mapToDouble(Item::subtotal)
                .sum();
    }

    public List<Item> getItens() {
        return Collections.unmodifiableList(itens);
    }
}
