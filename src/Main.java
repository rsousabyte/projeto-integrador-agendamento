import java.util.Scanner;

import Cadastro.Cadastro;
import Cadastro.Dados;
import Cadastro.Login;
import Usuarios.Administrador;
import Usuarios.Fornecedor;
import Usuarios.TimeOperacao;
import Usuarios.TimePlanejamento;

public class Main {
    public static void main(String[] args) throws Exception {

        String codificacao = System.getProperty("stdin.encoding", "Cp850");
        Scanner scanner = new Scanner(System.in, codificacao);

        Dados.carregar();
        Dados.carregarAgendamento();
        Dados.carregarHorarios();
        Dados.carregarOperacao();

        boolean sistemaLigado = true;

        while (sistemaLigado) {
            System.out.println("\n|-------------------------|");
            System.out.println("|-- Cadastro de usuário --|");
            System.out.println("|-------------------------|");

            String emailLogado = telaInicial(scanner);

            if (emailLogado == null) {
                sistemaLigado = false;
            } else {
                System.out.println("Bem-vindo ao sistema!");

                int posicao = Dados.emails.indexOf(emailLogado);
                String tipo = Dados.tipos.get(posicao);

                abrirTela(tipo, emailLogado, scanner);
                System.out.println("\nSessão finalizada. Voltando para a tela inicial...");
            }
        }

        System.out.println("Sistema encerrado.");
        scanner.close();
    }

    public static String telaInicial(Scanner scanner) throws Exception {
        String emailLogado = null;

        while (emailLogado == null) {
            System.out.print("\nPossui cadastro? (Sim ou Não | digite Sair para encerrar o sistema): ");
            String possui = scanner.nextLine().trim();

            if (possui.equalsIgnoreCase("Sair")) {
                return null;
            } else if (possui.equalsIgnoreCase("Sim") || possui.equalsIgnoreCase("s")) {
                emailLogado = Login.executar(scanner);
            } else if (possui.equalsIgnoreCase("Não") || possui.equalsIgnoreCase("Nao")
                    || possui.equalsIgnoreCase("n")) {
                emailLogado = Cadastro.executar(scanner);
            } else {
                System.out.println("Resposta inválida. Digite Sim, Não ou Sair.");
            }
        }

        return emailLogado;
    }

    public static void abrirTela(String tipo, String email, Scanner scanner) throws Exception {
        if (tipo.equals("4")) {
            Fornecedor.executar(scanner, email);
        } else if (tipo.equals("3")) {
            TimePlanejamento.executar(scanner);
        } else if (tipo.equals("2")) {
            TimeOperacao.executar(scanner);
        } else if (tipo.equals("1")) {
            Administrador.executar(scanner, email);
        }
    }
}