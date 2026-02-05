package estoque;

import estoque.service.*;
import estoque.IOexception.EstoqueException;
import estoque.view.ConsoleView;

public class Main {
    public static void main(String[] args) {

        EstoqueService estoque = new EstoqueServiceImplement();
        ConsoleView view = new ConsoleView();

        while (true) {

            //Menu inicial
            try {
                view.mostrar("\n1 - Adicionar | 2 - Remover | 3 - Ver Estoque | 4 - Sair");
                String opcao = view.lerTexto("Escolha: ");

                //Opções para escolher
                switch (opcao) {
                    case "1":
                        estoque.adicionar(
                                view.lerTexto("Nome do item: "), view.lerNumero("Quantidade: ")
                        );
                        break;
                    case "2":
                        estoque.remover(
                                view.lerTexto("Nome do item: "), view.lerNumero("Quantidade: ")
                        );
                        break;
                    case "3":
                        estoque.listar();
                        break;
                    case "4":
                        view.mostrar("Saindo. . .");
                        return;
                    default:
                        view.mostrar("Opção inválida.");
                }


            }

            //Mensagens de erro
            catch (EstoqueException e) {
                view.mostrar("Erro: " + e.getMessage());
            }
            catch (NumberFormatException e) {
                view.mostrar("Digite um número válido.");
            }

        }
    }
}