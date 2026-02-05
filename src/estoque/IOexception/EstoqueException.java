package estoque.IOexception;

public class EstoqueException extends RuntimeException {

    //Função apenas para mensagens de erro
    public EstoqueException(String mensagem) {
        super(mensagem);
    }
}
