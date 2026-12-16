package Usuarios;

import java.util.Scanner;
import Cadastro.Dados;

public class TimePlanejamento {

    public static void executar(Scanner scanner) throws Exception {
        System.out.println("|--------------------------|");
        System.out.println("|-- Time de Planejamento --|");
        System.out.println("|--------------------------|");

        mostrarRegistrosFornecedores();
        mostrarRegistrosTimeOperacao();
        confirmarAgendamentos(scanner);
        alterarStatusCaminhoes(scanner);

        System.out.println("\nRegistros do planejamento finalizados.");
    }

    public static void mostrarRegistrosFornecedores() {
        System.out.println("\n|----- Registros dos fornecedores -----|");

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
            System.out.println("   Placa(s): " + Dados.placas.get(i));
            System.out.println("   Dia/horário: " + Dados.dias.get(i) + " às " + Dados.horarios.get(i));
            System.out.println("   Quantidade: " + Dados.qtd.get(i) + " | Tipos: " + Dados.tiposprodutos.get(i));
            System.out.println("   Agendamento: " + Dados.confirmacoes.get(i));
            System.out.println("   Status: " + Dados.statusAg.get(i)); 
        }
    }

    public static void mostrarRegistrosTimeOperacao() {
        System.out.println("\n|----- Registros do time de operação -----|");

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
            String[] placas = Dados.placasDoAgendamento(i);
            String[] chegadas = Dados.chegadasDoAgendamento(i);
            String[] saidas = Dados.saidasDoAgendamento(i);

            for (int c = 0; c < placas.length; c++) {
                System.out.println("Agendamento " + (i + 1) + " | Placa: " + placas[c]
                        + " | Chegada: " + chegadas[c]
                        + " | Saída: " + saidas[c]);
            }
        }
    }

    public static void confirmarAgendamentos(Scanner scanner) throws Exception {
        if (Dados.agEmails.isEmpty()) {
            return;
        }

        System.out.println("|----- Confirmar agendamentos -----|");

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

            if (Fornecedor.confirmar(scanner, "Deseja confirmar o agendamento da(s) placa(s) "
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
        System.out.println("\n|----- Alterar status dos caminhões -----|");

        while (true) {
            int escolha = lerNumeroEntre(scanner,
                    "\nDigite o número do caminhão para editar o status (0 para finalizar): ",
                    0, Dados.agEmails.size());

            if (escolha == 0) {
                return;
            }

            int posicao = escolha - 1;

            System.out.println("Status atual: " + Dados.statusAg.get(posicao));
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
            System.out.println("Status atualizado: " + novoStatus);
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