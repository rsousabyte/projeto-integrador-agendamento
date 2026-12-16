package Usuarios;

import java.util.ArrayList;
import java.util.Scanner;
import Cadastro.Dados;

public class TimeOperacao {
    public static void executar(Scanner scanner) throws Exception {
        System.out.println("|---------------------|");
        System.out.println("|  Time de Operação   |");
        System.out.println("|---------------------|");
        System.out.println("Preencha as informações: ");

        if (Dados.equipeIntegrantes.isEmpty()) {
            registrarEquipes(scanner);
            System.out.println("Registro das equipes salvo!");
        } else {
            mostrarEquipes();
            if (Fornecedor.confirmar(scanner, "Deseja atualizar o registro das equipes?")) {
                registrarEquipes(scanner);
                System.out.println("Registro das equipes salvo!");
            }
        }

        mostrarRegistrosFornecedores();
        registrarChegadaSaida(scanner);
        System.out.println("\nRegistros da operação finalizados.");
    }

    public static void registrarEquipes(Scanner scanner) throws Exception {
        int equipes = TimePlanejamento.lerNumeroEntre(scanner, "Digite o número de equipes (de 1 a 20): ", 1, 20);

        ArrayList<String> integrantes = new ArrayList<>();
        ArrayList<String> docas = new ArrayList<>();

        for (int i = 1; i <= equipes; i++) {
            System.out.println("\n|----- Equipe " + i + " -----|");

            int qtdIntegrantes = lerNumeroPositivo(scanner,
                    "Digite o número de integrantes da equipe " + i + ": ");

            int doca;
            while (true) {
                doca = lerNumeroPositivo(scanner, "Digite o número da doca designada para a equipe " + i + ": ");

                if (!docas.contains(String.valueOf(doca))) {
                    break;
                }
                System.out.println("A doca " + doca + " já foi designada para outra equipe.");
            }

            integrantes.add(String.valueOf(qtdIntegrantes));
            docas.add(String.valueOf(doca));
        }

        Dados.registrarEquipes(integrantes, docas);
    }

    public static void mostrarEquipes() {
        System.out.println("\n|----- Equipes registradas -----|");
        for (int i = 0; i < Dados.equipeIntegrantes.size(); i++) {
            System.out.println("   Equipe " + (i + 1) + " | Integrantes: " + Dados.equipeIntegrantes.get(i)
                    + " | Doca designada: " + Dados.equipeDocas.get(i));
        }
    }

    public static int lerNumeroPositivo(Scanner scanner, String pergunta) {
        while (true) {
            System.out.println(pergunta);
            String texto = scanner.nextLine().trim();

            try {
                int numero = Integer.parseInt(texto);

                if (numero > 0) {
                    return numero;
                }
                System.out.println("A quantidade deve ser maior que zero.");
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido! Digite apenas números.");
            }
        }
    }

    public static void mostrarRegistrosFornecedores() {
        System.out.println("|----- Registros dos fornecedores -----|");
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
            System.out.println("   Dia/horário: " + Dados.dias.get(i) + " às " + Dados.horarios.get(i));
            System.out.println("   Quantidade: " + Dados.qtd.get(i) + " | Tipos: " + Dados.tiposprodutos.get(i));
            System.out.println("   Status: " + Dados.statusAg.get(i));

            String[] placas = Dados.placasDoAgendamento(i);
            String[] chegadas = Dados.chegadasDoAgendamento(i);
            String[] saidas = Dados.saidasDoAgendamento(i);

            System.out.println("   Caminhões:");
            for (int c = 0; c < placas.length; c++) {
                System.out.println("     " + (c + 1) + ") Placa: " + placas[c]
                        + " | Chegada: " + chegadas[c] + " | Saída: " + saidas[c]);
            }
        }
    }

    public static void registrarChegadaSaida(Scanner scanner) throws Exception {
        if (Dados.agEmails.isEmpty()) {
            return;
        }

        while (true) {
            int escolha = TimePlanejamento.lerNumeroEntre(scanner,
                    "\nDigite o número do agendamento para registrar chegada e saída (0 para finalizar): ",
                    0, Dados.agEmails.size());

            if (escolha == 0) {
                return;
            }

            int posicao = escolha - 1;

            int caminhao = escolherCaminhao(scanner, posicao);

            if (caminhao == -1) {
                continue; 
            }

            String[] placas = Dados.placasDoAgendamento(posicao);
            String[] chegadas = Dados.chegadasDoAgendamento(posicao);
            String[] saidas = Dados.saidasDoAgendamento(posicao);

            if (!chegadas[caminhao].equals("-")) {
                System.out.println("O caminhão " + placas[caminhao] + " já tem chegada " + chegadas[caminhao]
                        + " e saída " + saidas[caminhao] + ".");

                if (!Fornecedor.confirmar(scanner, "Deseja substituir?")) {
                    continue;
                }
            }

            String chegada = lerHorario(scanner, "Digite o horário de chegada (HH:mm): ");

            String saida;
            while (true) {
                saida = lerHorario(scanner, "Digite o horário de saída (HH:mm): ");

                if (saida.compareTo(chegada) > 0) {
                    break; 
                }

                if (saida.equals(chegada)) {
                    System.out.println("A saída não pode ser igual à chegada (" + chegada + ").");
                    continue;
                }

                if (Fornecedor.confirmar(scanner, "A saída " + saida + " é antes da chegada " + chegada
                        + ". O caminhão saiu no dia seguinte?")) {
                    saida = saida + " (+1 dia)";
                    break;
                }
            }

            Dados.registrarHorarios(posicao, caminhao, chegada, saida);
            System.out.println("Horários do caminhão " + placas[caminhao] + " registrados!");
        }
    }

    public static int escolherCaminhao(Scanner scanner, int posicao) {
        String[] placas = Dados.placasDoAgendamento(posicao);

        if (placas.length == 1) {
            return 0;
        }

        String[] chegadas = Dados.chegadasDoAgendamento(posicao);
        String[] saidas = Dados.saidasDoAgendamento(posicao);

        System.out.println("\nEsse agendamento tem " + placas.length + " caminhões:");
        for (int c = 0; c < placas.length; c++) {
            System.out.println((c + 1) + " - " + placas[c]
                    + " | Chegada: " + chegadas[c] + " | Saída: " + saidas[c]);
        }

        int escolha = TimePlanejamento.lerNumeroEntre(scanner,
                "Digite o número do caminhão (0 para voltar): ", 0, placas.length);

        return escolha - 1;
    }

    public static String lerHorario(Scanner scanner, String pergunta) {
        while (true) {
            System.out.println(pergunta);
            String horario = scanner.nextLine().trim();

            if (horario.matches("([01][0-9]|2[0-3]):[0-5][0-9]")) {
                return horario;
            }
            System.out.println("Horário inválido! Use o formato HH:mm, por exemplo 08:30.");
        }
    }
}
