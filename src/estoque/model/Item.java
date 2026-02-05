package estoque.model;

public class Item {
    private String nome;
    private int quantidade;

    //Construtor
    public Item (String nome, int quantidade) {
        this.nome = nome;
        this.quantidade = quantidade;
    }

    //Adiciona itens
    public void adicionar (int qtd) {
        quantidade += qtd;
    }

    //Remove itens
    public void remover (int qtd) {
        quantidade -= qtd;
    }

    //Guarda o nome do item
    public String getNome() {
        return nome;
    }

    //Guarda a quantidade do item
    public int getQuantidade() {
        return quantidade;
    }
}
