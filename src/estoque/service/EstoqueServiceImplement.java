package estoque.service;

import estoque.model.Item;
import estoque.IOexception.EstoqueException;

import java.util.HashMap;
import java.util.Map;

public class EstoqueServiceImplement implements EstoqueService {

    //Estrutura de dados do estoque, equivalente ao "estoque= {}" do Python
    private Map<String, Item> itens = new HashMap<>();

    //Basicamente, isso faz o estoque criar o item na estrutura, também invalida caso o número seja menor que zero.
    @Override
    public void adicionar(String nome, int quantidade) {
        if (quantidade <=0) {
            throw new EstoqueException("Quantidade deve ser maior que zero. Quantidade inválida.");
        }

        itens.computeIfAbsent(nome, n -> new Item(n, 0)).adicionar(quantidade);
    }

    //Isso faz o item ser removido da estrutura, também invalida caso item não exista.
    @Override
    public void remover(String nome, int quantidade) {
        Item item = itens.get(nome);

        if (item == null) {
            throw new EstoqueException("Item não encontrado");
        }
        if (quantidade <=0) {
            throw new EstoqueException("Quantidade inválida.");
        }
        if (item.getQuantidade() < quantidade) {
            throw new EstoqueException("Quantidade insuficiente.");
        }

        item.remover(quantidade);

        if (item.getQuantidade() == 0) {
            itens.remove(nome);
        }
    }

    //Basicamente, isso faz a demonstração do estoque, também mostra caso o estoque esteja vazio.
    @Override
    public void listar() {
        if (itens.isEmpty()) {
            System.out.println("Estoque vazio.");
            return;
        }

        System.out.println("\n--- Estoque Atual ---");
        for (Item item : itens.values()) {
            System.out.println(item.getNome() + ": " + item.getQuantidade());
        }
    }
}
