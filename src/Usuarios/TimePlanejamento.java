package Usuarios;

import java.util.Scanner;
import Cadastro.Dados;

public class TimePlanejamento {
    public static final String VERDE = "\u001B[32m";
    public static final String AMARELO = "\u001B[33m";
    public static final String VERMELHO = "\u001B[31m";
    public static final String RESET = "\u001B[0m";

    public static void executar(Scanner scanner) throws Exception {
        System.out.println("|--------------------------|");
        System.out.println("|   Time de Planejamento   |");
        System.out.println("|--------------------------|");

        mostrarRegistrosFornecedores();   
        mostrarRegistrosTimeOperacao();   
        confirmarAgendamentos(scanner);   
        alterarStatusCaminhoes(scanner);  

        System.out.println("\nRegistros do planejamento finalizados.");
    }

    public static void mostrarRegistrosFornecedores() {
        System.out.println("|--------------------------------|");
        System.out.println("|   Registros dos fornecedores   |");
        System.out.println("|--------------------------------|");

        if (Dados.agEmails.isEmpty()) {
            System.out.println("Nenhum agendamento cadastrado ainda.");
            return;
        }

        for (int i = 0; i < Dados.agEmails.size(); i++) {

            String email = Dados.agEmails.get(i);
            int posicaoUsuario = Dados.emails.indexOf(email);
            String nome = email;
            if (posicaoUsuario != -1) {
                nome = Dados.nomes.get(posicaoUsuario);
            }

            System.out.println("\n" + (i + 1) + ") Fornecedor: " + nome);
            System.out.println("   Placa: " + Dados.placas.get(i));
            System.out.println("   Dia/horário: " + Dados.dias.get(i) + " às " + Dados.horarios.get(i));
            System.out.println("   Quantidade: " + Dados.qtd.get(i) + " | Tipos: " + Dados.tiposprodutos.get(i));
            System.out.println("   Agendamento: " + Dados.confirmacoes.get(i));
            System.out.println("   Status: " + colorir(Dados.statusAg.get(i)));
        }
    }

    public static void mostrarRegistrosTimeOperacao() {
        System.out.println("|-----------------------------------|");
        System.out.println("|   Registros do time de operação   |");
        System.out.println("|-----------------------------------|");

        if (Dados.equipeIntegrantes.isEmpty()) {
            System.out.println("O time de operação ainda não registrou as equipes.");
        } else {
            System.out.println("Número de equipes: " + Dados.equipeIntegrantes.size());

            for (int i = 0; i < Dados.equipeIntegrantes.size(); i++) {
                System.out.println("   Equipe " + (i + 1) + " | Integrantes: " + Dados.equipeIntegrantes.get(i)
                        + " | Doca designada: " + Dados.equipeDocas.get(i));
            }
        }

        if (Dados.horarioChegadas.isEmpty()) {
            System.out.println("\nNenhum horário de chegada/saída registrado ainda.");
            return;
        }

        System.out.println("\nChegadas e saídas dos caminhões:");
        for (int i = 0; i < Dados.horarioChegadas.size(); i++) {
            System.out.println((i + 1) + ") Placa: " + Dados.placas.get(i)
                    + " | Chegada: " + Dados.horarioChegadas.get(i)
                    + " | Saída: " + Dados.horarioSaidas.get(i));
        }
    }

    public static void confirmarAgendamentos(Scanner scanner) throws Exception {
        if (Dados.agEmails.isEmpty()) {
            return; 
        }

        System.out.println("|----------------------------|");
        System.out.println("|   Confirmar agendamentos   |");
        System.out.println("|----------------------------|");

        while (true) {
            int escolha = lerNumeroEntre(scanner,
                    "\nDigite o número do agendamento para confirmar (0 para seguir): ",
                    0, Dados.agEmails.size());

            if (escolha == 0) {
                return;
            }

            int posicao = escolha - 1;

            if (Dados.confirmacoes.get(posicao).equals("Confirmado")) {
                System.out.println("Esse agendamento já está confirmado.");
                continue;
            }

            if (Fornecedor.confirmar(scanner, "Deseja confirmar o agendamento da placa "
                    + Dados.placas.get(posicao) + "?")) {
                Dados.confirmarAgendamento(posicao);
                System.out.println("Agendamento confirmado!");
            }
        }
    }

    public static void alterarStatusCaminhoes(Scanner scanner) throws Exception {
        if (Dados.agEmails.isEmpty()) {
            return;
        }

        mostrarRegistrosFornecedores();
        System.out.println("|----------------------------------|");
        System.out.println("|   Alterar status dos caminhões   |");
        System.out.println("|----------------------------------|");

        while (true) {
            int escolha = lerNumeroEntre(scanner,
                    "\nDigite o número do caminhão para editar o status (0 para finalizar): ",
                    0, Dados.agEmails.size());

            if (escolha == 0) {
                return;
            }

            int posicao = escolha - 1;

            System.out.println("Status atual: " + colorir(Dados.statusAg.get(posicao)));
            System.out.println("Escolha o novo status:");
            System.out.println("1 - A caminho");
            System.out.println("2 - Atrasado");
            System.out.println("3 - Não iniciou trajeto");

            int opcao = lerNumeroEntre(scanner, "Opção: ", 1, 3);

            String novoStatus;
            if (opcao == 1) {
                novoStatus = "A caminho";
            } else if (opcao == 2) {
                novoStatus = "Atrasado";
            } else {
                novoStatus = "Não iniciou trajeto";
            }

            Dados.alterarStatus(posicao, novoStatus);
            System.out.println("Status atualizado: " + colorir(novoStatus));
        }
    }


    //A caminho = verde, Atrasado = amarelo, Não iniciou trajeto = vermelho.
    public static String colorir(String status) {
        if (status.equals("A caminho")) {
            return VERDE + status + RESET;
        } else if (status.equals("Atrasado")) {
            return AMARELO + status + RESET;
        } else {
            return VERMELHO + status + RESET;
        }
    }

    public static int lerNumeroEntre(Scanner scanner, String pergunta, int minimo, int maximo) {
        while (true) {
            System.out.println(pergunta);
            String texto = scanner.nextLine().trim();

            try {
                int numero = Integer.parseInt(texto);

                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }
                System.out.println("Opção inválida. Digite um número de " + minimo + " a " + maximo + ".");
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido! Digite apenas números.");
            }
        }
    }
}