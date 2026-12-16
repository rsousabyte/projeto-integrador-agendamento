package Cadastro;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Dados {
    public static ArrayList<String> tipos = new ArrayList<>();
    public static ArrayList<String> nomes = new ArrayList<>();
    public static ArrayList<String> emails = new ArrayList<>();
    public static ArrayList<String> senhas = new ArrayList<>();

    public static ArrayList<String> agEmails = new ArrayList<>();
    public static ArrayList<String> qtd = new ArrayList<>();
    public static ArrayList<String> tiposprodutos = new ArrayList<>();
    public static ArrayList<String> placas = new ArrayList<>();
    public static ArrayList<String> dias = new ArrayList<>();
    public static ArrayList<String> horarios = new ArrayList<>();
    public static ArrayList<String> statusAg = new ArrayList<>();
    public static ArrayList<String> confirmacoes = new ArrayList<>();
    public static ArrayList<String> qtdCaminhoes = new ArrayList<>();

    public static ArrayList<String> horarioChegadas = new ArrayList<>();
    public static ArrayList<String> horarioSaidas = new ArrayList<>();

    public static ArrayList<String> equipeIntegrantes = new ArrayList<>();
    public static ArrayList<String> equipeDocas = new ArrayList<>();

    private static String valor(String parte) {
        int posicao = parte.indexOf(": ");

        if (posicao == -1) {
            return parte.trim();
        }

        return parte.substring(posicao + 2).trim();
    }

    public static String[] placasDoAgendamento(int posicao) {
        return placas.get(posicao).split(", ");
    }

    public static String[] chegadasDoAgendamento(int posicao) {
        return horarioChegadas.get(posicao).split(", ");
    }

    public static String[] saidasDoAgendamento(int posicao) {
        return horarioSaidas.get(posicao).split(", ");
    }

    public static String criarHorariosVazios(String placasDoAgendamento) {
        int quantidade = placasDoAgendamento.split(", ").length;

        String resultado = "-";
        for (int i = 1; i < quantidade; i++) {
            resultado = resultado + ", -";
        }
        return resultado;
    }

    public static String ajustarHorarios(String horariosDoAgendamento, int quantidade) {
        String[] partes = horariosDoAgendamento.split(", ");

        String resultado = "";
        for (int i = 0; i < quantidade; i++) {
            String item = "-";
            if (i < partes.length && !partes[i].isBlank()) {
                item = partes[i].trim();
            }

            if (i == 0) {
                resultado = item;
            } else {
                resultado = resultado + ", " + item;
            }
        }
        return resultado;
    }

    public static void salvar(String nome, String email, String senha, String tipo) throws Exception {
        FileWriter arquivo = new FileWriter("usuarios.txt", true);
        arquivo.write("Nome: " + nome + " ;" + "E-mail: " + email + " ;" + "Senha: " + senha + " ;" + "Tipo: "
                + tipo + "\n");
        arquivo.close();
    }

    public static void carregar() throws Exception {
        File arquivo = new File("usuarios.txt");

        if (arquivo.exists()) {
            Scanner leitor = new Scanner(arquivo);

            while (leitor.hasNextLine()) {
                String linha = leitor.nextLine();

                if (linha.isBlank()) {
                    continue;
                }

                String[] partes = linha.split(";");

                if (partes.length < 4) {
                    continue;
                }

                nomes.add(valor(partes[0]));
                emails.add(valor(partes[1]));
                senhas.add(valor(partes[2]));
                tipos.add(valor(partes[3]));
            }

            leitor.close();
        }
    }

    public static void salvarAgendamentos() throws Exception {
        FileWriter arquivoAgendamento = new FileWriter("agendamentos.txt");

        for (int i = 0; i < agEmails.size(); i++) {
            arquivoAgendamento.write("E-mail do agendamento: " + agEmails.get(i) + " ;"
                    + "Quantidade: " + qtd.get(i) + " ;"
                    + "Tipo de produto: " + tiposprodutos.get(i) + " ;"
                    + "Placa do veículo: " + placas.get(i) + " ;"
                    + "Dia: " + dias.get(i) + " ;"
                    + "Horário: " + horarios.get(i) + " ;"
                    + "Status: " + statusAg.get(i) + " ;"
                    + "Confirmação: " + confirmacoes.get(i) + " ;"
                    + "Quantidade de caminhões: " + qtdCaminhoes.get(i) + "\n");
        }

        arquivoAgendamento.close();
    }

    public static void registrarAgendamento(String email, String quantidade, String tipoDeProduto,
            String placa, String dia, String horario, String status, String caminhoes) throws Exception {
        agEmails.add(email);
        qtd.add(quantidade);
        tiposprodutos.add(tipoDeProduto);
        placas.add(placa);
        dias.add(dia);
        horarios.add(horario);
        statusAg.add(status);
        confirmacoes.add("Pendente");
        qtdCaminhoes.add(caminhoes);

        String vazios = criarHorariosVazios(placa);
        horarioChegadas.add(vazios);
        horarioSaidas.add(vazios);

        salvarAgendamentos();
        salvarHorarios();
    }

    public static void confirmarAgendamento(int posicao) throws Exception {
        confirmacoes.set(posicao, "Confirmado");
        salvarAgendamentos();
    }

    public static void alterarStatus(int posicao, String novoStatus) throws Exception {
        statusAg.set(posicao, novoStatus);
        salvarAgendamentos();
    }

    public static void carregarAgendamento() throws Exception {
        File arquivo = new File("agendamentos.txt");

        if (arquivo.exists()) {
            Scanner leitor = new Scanner(arquivo);

            while (leitor.hasNextLine()) {
                String linha = leitor.nextLine();

                if (linha.isBlank()) {
                    continue;
                }

                String[] partes = linha.split(";");

                if (partes.length < 7) {
                    continue;
                }

                agEmails.add(valor(partes[0]));
                qtd.add(valor(partes[1]));
                tiposprodutos.add(valor(partes[2]));
                placas.add(valor(partes[3]));
                dias.add(valor(partes[4]));
                horarios.add(valor(partes[5]));
                statusAg.add(valor(partes[6]));

                if (partes.length >= 8) {
                    confirmacoes.add(valor(partes[7]));
                } else {
                    confirmacoes.add("Pendente");
                }

                if (partes.length >= 9) {
                    qtdCaminhoes.add(valor(partes[8]));
                } else {
                    qtdCaminhoes.add("1");
                }
            }

            leitor.close();
        }
    }

    public static void salvarHorarios() throws Exception {
        FileWriter arquivo = new FileWriter("chegadas_saidas.txt");
        for (int i = 0; i < horarioChegadas.size(); i++) {
            arquivo.write("Horário das chegadas: " + horarioChegadas.get(i) + " ;" + "Horário das saídas: "
                    + horarioSaidas.get(i) + "\n");
        }
        arquivo.close();
    }

    public static void registrarHorarios(int posicao, int caminhao, String chegada, String saida)
            throws Exception {
        String[] chegadas = chegadasDoAgendamento(posicao);
        String[] saidas = saidasDoAgendamento(posicao);

        chegadas[caminhao] = chegada;
        saidas[caminhao] = saida;

        horarioChegadas.set(posicao, String.join(", ", chegadas));
        horarioSaidas.set(posicao, String.join(", ", saidas));

        salvarHorarios();
    }

    public static void carregarHorarios() throws Exception {
        File arquivo = new File("chegadas_saidas.txt");

        if (arquivo.exists()) {
            Scanner leitor = new Scanner(arquivo);

            while (leitor.hasNextLine()) {
                String linha = leitor.nextLine();

                if (linha.isBlank()) {
                    continue;
                }

                String[] partes = linha.split(";");

                if (partes.length < 2) {
                    horarioChegadas.add("-");
                    horarioSaidas.add("-");
                    continue;
                }

                horarioChegadas.add(valor(partes[0]));
                horarioSaidas.add(valor(partes[1]));
            }

            leitor.close();
        }

        while (horarioChegadas.size() < agEmails.size()) {
            horarioChegadas.add("-");
            horarioSaidas.add("-");
        }
        while (horarioChegadas.size() > agEmails.size()) {
            horarioChegadas.remove(horarioChegadas.size() - 1);
            horarioSaidas.remove(horarioSaidas.size() - 1);
        }

        for (int i = 0; i < agEmails.size(); i++) {
            int quantidadeDeCaminhoes = placasDoAgendamento(i).length;
            horarioChegadas.set(i, ajustarHorarios(horarioChegadas.get(i), quantidadeDeCaminhoes));
            horarioSaidas.set(i, ajustarHorarios(horarioSaidas.get(i), quantidadeDeCaminhoes));
        }
    }

    public static void registrarEquipes(ArrayList<String> integrantes, ArrayList<String> docas)
            throws Exception {
        equipeIntegrantes.clear();
        equipeDocas.clear();
        equipeIntegrantes.addAll(integrantes);
        equipeDocas.addAll(docas);

        salvarEquipes();
    }

    public static void salvarEquipes() throws Exception {
        FileWriter arquivo = new FileWriter("operacao.txt");

        for (int i = 0; i < equipeIntegrantes.size(); i++) {
            arquivo.write("Equipe: " + (i + 1) + " ;" + "Integrantes: " + equipeIntegrantes.get(i) + " ;"
                    + "Doca: " + equipeDocas.get(i) + "\n");
        }

        arquivo.close();
    }

    public static void carregarOperacao() throws Exception {
        File arquivo = new File("operacao.txt");

        if (arquivo.exists()) {
            Scanner leitor = new Scanner(arquivo);

            while (leitor.hasNextLine()) {
                String linha = leitor.nextLine();

                if (linha.isBlank()) {
                    continue;
                }

                String[] partes = linha.split(";");

                if (partes.length < 3) {
                    continue;
                }

                equipeIntegrantes.add(valor(partes[1]));
                equipeDocas.add(valor(partes[2]));
            }

            leitor.close();
        }
    }
}
