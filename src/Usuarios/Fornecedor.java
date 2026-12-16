package Usuarios;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;
import Cadastro.Dados;

public class Fornecedor {

    public static final int CAPACIDADE_POR_HORARIO = 3;

    public static final String[] HORARIOS = {
            "06:00", "08:00", "10:00", "12:00",   // Turno 1
            "14:00", "16:00", "18:00", "20:00",   // Turno 2
            "22:00", "00:00", "02:00", "04:00"    // Turno 3
    };
    public static final String[] TURNOS = {
            "Turno 1 (06:00 às 14:00)",
            "Turno 2 (14:00 às 22:00)",
            "Turno 3 (22:00 às 06:00)"
    };
    public static void executar(Scanner scanner, String emailFornecedor) throws Exception {
        boolean agendado = false;
        boolean desistiu = false;

        while (!agendado && !desistiu) {
            String[] carga = telaCadastroCarga(scanner);
            agendado = telaAgendamento(scanner, emailFornecedor, carga);

            if (!agendado && !confirmar(scanner, "Deseja continuar o agendamento?")) {
                desistiu = true;
            }
        }

        if (agendado) {
            System.out.println("\nObrigado! Agendamento finalizado.");
        } else {
            System.out.println("\nAgendamento cancelado. Nada foi salvo.");
        }
    }

    public static String[] telaCadastroCarga(Scanner scanner) {
        System.out.println("|------------------|");
        System.out.println("|--- Fornecedor ---|");
        System.out.println("|------------------|");
        System.out.println("\n|----- Cadastro de carga -----|");
        System.out.println("Preencha as informações: ");

        int qtd = lerNumeroPositivo(scanner, "\nDigite a quantidade de produtos: ");
        String tiposProdutos;
        while (true) {
            System.out.println("\nDigite os tipos de produto: ");
            tiposProdutos = scanner.nextLine().trim();

            boolean caracteresValidos = tiposProdutos.matches("[A-Za-zÀ-ÿ0-9 ,]+");

            boolean temConteudo = tiposProdutos.matches(".*[A-Za-zÀ-ÿ0-9].*");

            if (caracteresValidos && temConteudo) {
                break;
            }

            System.out.println("Use só letras, números e vírgulas (sem outros símbolos).");
        }

        int caminhoes = TimePlanejamento.lerNumeroEntre(scanner,
                "\nDigite a quantidade de caminhões (de 1 a " + CAPACIDADE_POR_HORARIO
                        + ", o máximo que o CD recebe por horário): ",
                1, CAPACIDADE_POR_HORARIO);
        String placas = lerPlacas(scanner, caminhoes);

        System.out.println("\nPressione ENTER para ir ao próximo passo (Próximo)...");
        scanner.nextLine();

        return new String[] { String.valueOf(qtd), tiposProdutos, placas, String.valueOf(caminhoes) };
    }

    public static String lerPlacas(Scanner scanner, int quantidadeDeCaminhoes) {
        ArrayList<String> placas = new ArrayList<>();

        for (int numero = 1; numero <= quantidadeDeCaminhoes; numero++) {
            while (true) {
                System.out.println("Digite a placa do caminhão " + numero + " de " + quantidadeDeCaminhoes + ": ");
                String placa = scanner.nextLine().trim().toUpperCase();

                if (!placa.matches("[A-Z]{3}[0-9][A-Z0-9][0-9]{2}")) {
                    System.out.println("Placa inválida! Use o formato ABC1D23 ou ABC1234.");
                } else if (placas.contains(placa)) {
                    System.out.println("Essa placa já foi digitada. Cada caminhão tem uma placa diferente.");
                } else {
                    placas.add(placa);
                    break;
                }
            }
        }

        return String.join(", ", placas);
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

    public static boolean telaAgendamento(Scanner scanner, String emailFornecedor, String[] carga) throws Exception {
        System.out.println("|----- Agendamento -----|");
        System.out.println("Seleção de dia e horário para descarregamento.");

        while (true) {
            String dia = escolherDia(scanner);
            if (dia == null) {
                return false;
            }

            String placaRepetida = placaJaAgendada(dia, carga[2]);
            if (placaRepetida != null) {
                System.out.println("A placa " + placaRepetida + " já tem um agendamento no dia " + dia
                        + ". Escolha outro dia.");
                continue;
            }

            String horario = escolherHorario(scanner, dia, Integer.parseInt(carga[3]));
            if (horario == null) {
                continue;
            }

            System.out.println("\n|----- Resumo do agendamento -----|");
            System.out.println("Quantidade de produtos: " + carga[0]);
            System.out.println("Tipos: " + carga[1]);
            System.out.println("Quantidade de caminhões: " + carga[3]);
            System.out.println("Placa(s): " + carga[2]);
            System.out.println("Dia: " + dia + " às " + horario);

            if (confirmar(scanner, "Deseja confirmar o agendamento?")) {
                Dados.registrarAgendamento(emailFornecedor, carga[0], carga[1], carga[2],
                        dia, horario, "Não iniciou trajeto", carga[3]);

                System.out.println("Agendamento confirmado com sucesso!");
                return true;
            }
            System.out.println("Agendamento não confirmado. Escolha o dia e o horário novamente.");
        }
    }

    public static String escolherDia(Scanner scanner) {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        int quantidadeDeDias = 5;

        while (true) {
            System.out.println("\nSelecione o dia para descarregamento:");
            for (int i = 1; i <= quantidadeDeDias; i++) {
                LocalDate dia = LocalDate.now().plusDays(i);
                System.out.println(i + " - " + dia.format(formato));
            }
            System.out.println("0 - Voltar");

            String texto = scanner.nextLine().trim();
            int escolha;

            try {
                escolha = Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido! Digite apenas números.");
                continue;
            }

            if (escolha == 0) {
                return null;
            }

            if (escolha < 1 || escolha > quantidadeDeDias) {
                System.out.println("Opção inválida. Digite um número de 0 a " + quantidadeDeDias + ".");
                continue;
            }

            return LocalDate.now().plusDays(escolha).format(formato);
        }
    }

    public static boolean confirmar(Scanner scanner, String pergunta) {
        while (true) {
            System.out.println(pergunta + " (Sim ou Não)");
            String resposta = scanner.nextLine().trim();

            if (resposta.equalsIgnoreCase("Sim") || resposta.equalsIgnoreCase("s")) {
                return true;
            } else if (resposta.equalsIgnoreCase("Não") || resposta.equalsIgnoreCase("Nao")
                    || resposta.equalsIgnoreCase("n")) {
                return false;
            }
            System.out.println("Resposta inválida. Digite Sim ou Não.");
        }
    }

    public static String escolherHorario(Scanner scanner, String diaEscolhido, int caminhoesNecessarios) {
        while (true) {
            System.out.println("\nSelecione o horário para descarregamento:");

            for (int i = 0; i < HORARIOS.length; i++) {
                if (i % 4 == 0) {
                    System.out.println("|-- " + TURNOS[i / 4] + " --|");
                }

                int vagas = vagasLivres(diaEscolhido, HORARIOS[i]);

                if (vagas == 0) {
                    System.out.println((i + 1) + " - " + HORARIOS[i] + " (lotado)");
                } else if (vagas < caminhoesNecessarios) {
                    System.out.println((i + 1) + " - " + HORARIOS[i] + " (só " + vagas
                            + " vaga(s), você precisa de " + caminhoesNecessarios + ")");
                } else {
                    System.out.println((i + 1) + " - " + HORARIOS[i] + " (" + vagas + " vaga(s) livre(s))");
                }
            }
            System.out.println("0 - Voltar");

            String texto = scanner.nextLine().trim();
            int escolha;

            try {
                escolha = Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido! Digite apenas números.");
                continue;
            }

            if (escolha == 0) {
                return null;
            }

            if (escolha < 1 || escolha > HORARIOS.length) {
                System.out.println("Opção inválida. Digite um número de 0 a " + HORARIOS.length + ".");
                continue;
            }

            String horarioEscolhido = HORARIOS[escolha - 1];

            if (vagasLivres(diaEscolhido, horarioEscolhido) < caminhoesNecessarios) {
                System.out.println("Esse horário não tem vagas suficientes para " + caminhoesNecessarios
                        + " caminhão(ões). Escolha outro.");
                continue;
            }

            return horarioEscolhido;
        }
    }


    public static String placaJaAgendada(String dia, String placasNovas) {
        String[] novas = placasNovas.split(", ");

        for (int i = 0; i < Dados.dias.size(); i++) {
            if (Dados.dias.get(i).equals(dia)) {
                String[] existentes = Dados.placasDoAgendamento(i);

                for (String nova : novas) {
                    for (String existente : existentes) {
                        if (nova.equals(existente)) {
                            return nova;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static int caminhoesAgendados(String dia, String horario) {
        int total = 0;

        for (int i = 0; i < Dados.dias.size(); i++) {
            if (Dados.dias.get(i).equals(dia) && Dados.horarios.get(i).equals(horario)) {
                total = total + Dados.placasDoAgendamento(i).length;
            }
        }
        return total;
    }

    public static int vagasLivres(String dia, String horario) {
        int vagas = CAPACIDADE_POR_HORARIO - caminhoesAgendados(dia, horario);

        if (vagas < 0) {
            return 0;
        }
        return vagas;
    }
}