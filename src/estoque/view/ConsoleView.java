package estoque.view;

import java.util.Scanner;

public class ConsoleView {

    private Scanner scanner = new Scanner(System.in);

    //De modo geral, resume a parte de scanner, para mostrar o texto digitado, tanto do nome do item e quantidade.
    public void mostrar(String msg) {
        System.out.println(msg);
    }

    public String lerTexto(String msg) {
        System.out.print(msg);
        return scanner.nextLine();
    }

    public int lerNumero (String msg) {
        System.out.print(msg);
        return Integer.parseInt(scanner.nextLine());
    }
}
