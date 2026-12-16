package Usuarios;

import java.util.Scanner;

public class Administrador {
    public static void executar(Scanner scanner, String email) throws Exception {
        System.out.println("|-------------------|");
        System.out.println("|-- Administrador --|");
        System.out.println("|-------------------|");

        boolean sair = false;

        while (!sair) {
            System.out.println("\nSelecione a tela:");
            System.out.println(" 1 - Fornecedor");
            System.out.println(" 2 - Time de Operação");
            System.out.println(" 3 - Time de Planejamento");
            System.out.println(" 4 - Sair");
            String opcao = scanner.nextLine().trim();

            if (opcao.equals("1")) {
                Fornecedor.executar(scanner, email);
            } else if (opcao.equals("2")) {
                TimeOperacao.executar(scanner);
            } else if (opcao.equals("3")) {
                TimePlanejamento.executar(scanner);
            } else if (opcao.equals("4")) {
                System.out.println("Saindo da tela de Administrador.");
                sair = true;
            } else {
                System.out.println("Opção inválida. Digite um número de 1 a 4.");
            }
        }
    }
}
