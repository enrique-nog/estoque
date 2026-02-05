package estoque.service;

public interface EstoqueService {
    //Indica o que o estoque sabe fazer
    void adicionar(String nome, int quantidade);
    void remover(String nome, int quantidade);
    void listar();
}
