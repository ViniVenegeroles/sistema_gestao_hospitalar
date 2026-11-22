package Sistema_Gestao_Hospitalar;
import java.util.Scanner;

public class Main {
    private static Scanner entrada = new Scanner(System.in);
    private static Hospital hospital = new Hospital();

    public static void main(String[] args) {
        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro("\nSelecione uma Opção: ");
            executar(opcao);
        } while (opcao != 0);
    }

    private static void exibirMenu() {
        System.out.println();
        System.out.println("===== GESTÃO HOSPITALAR E TRIAGEM =====");
        System.out.println("1 - Cadastrar paciente");
        System.out.println("2 - Buscar paciente");
        System.out.println("3 - Remover paciente");
        System.out.println("4 - Listar pacientes (in-ordem, pré-ordem, pós-ordem)");
        System.out.println("5 - Colocar paciente na fila de espera");
        System.out.println("6 - Listar fila de espera");
        System.out.println("7 - Remover paciente da fila");
        System.out.println("8 - Chamar próximo e registrar consulta");
        System.out.println("9 - Ver histórico de consultas");
        System.out.println("10 - Buscar consulta por data");
        System.out.println("11 - Remover consulta do histórico");
        System.out.println("0 - Sair");
    }

    private static void executar(int opcao) {
        switch (opcao) {
            case 1:
                cadastrar();
                break;
            case 2:
                buscar();
                break;
            case 3:
                remover();
                break;
            case 4:
                hospital.listarPacientes();
                break;
            case 5:
                entrarNaFila();
                break;
            case 6:
                hospital.listarFila();
                break;
            case 7:
                sairDaFila();
                break;
            case 8:
                chamarProximo();
                break;
            case 9:
                hospital.listarHistorico(lerInteiro("Prontuário: "));
                break;
            case 10:
                buscarConsulta();
                break;
            case 11:
                removerConsulta();
                break;
            case 0:
                System.out.println("Encerrando o sistema.");
                break;
            default:
                System.out.println("Opção inválida.");
        }
    }

    private static void cadastrar() {
        int prontuario = lerInteiro("Prontuário: ");
        String nome = lerTexto("Nome: ");
        int idade = lerInteiro("Idade: ");
        if (hospital.cadastrarPaciente(prontuario, nome, idade)) {
            System.out.println("Paciente cadastrado com sucesso.");
        } else {
            System.out.println("Já existe um paciente com esse prontuário.");
        }
    }

    private static void buscar() {
        Paciente paciente = hospital.buscarPaciente(lerInteiro("Prontuário: "));
        if (paciente == null) {
            System.out.println("Paciente não encontrado.");
        } else {
            System.out.println(paciente);
        }
    }

    private static void remover() {
        if (hospital.removerPaciente(lerInteiro("Prontuário: "))) {
            System.out.println("Paciente removido do cadastro e da fila.");
        } else {
            System.out.println("Paciente não encontrado.");
        }
    }

    private static void entrarNaFila() {
        int prontuario = lerInteiro("Prontuário: ");
        int prioridade = 0;
        while (prioridade < 1 || prioridade > 3) {
            prioridade = lerInteiro("Prioridade (1-Emergência, 2-Urgente, 3-Normal): ");
        }
        System.out.println(hospital.entrarNaFila(prontuario, prioridade));
    }

    private static void sairDaFila() {
        if (hospital.sairDaFila(lerInteiro("Prontuário: "))) {
            System.out.println("Paciente removido da fila.");
        } else {
            System.out.println("Paciente não está na fila.");
        }
    }

    private static void chamarProximo() {
        Paciente proximo = hospital.proximoDaFila();
        if (proximo == null) {
            System.out.println("Não há pacientes na fila.");
            return;
        }
        System.out.println("Chamando: " + proximo);
        String data = lerTexto("Data da consulta (dd/mm/aaaa): ");
        String medico = lerTexto("Médico: ");
        String diagnostico = lerTexto("Diagnóstico: ");
        hospital.atenderProximo(new Consulta(data, medico, diagnostico));
        System.out.println("Atendimento registrado no histórico de " + proximo.getNome() + ".");
    }

    private static void buscarConsulta() {
        int prontuario = lerInteiro("Prontuário: ");
        String data = lerTexto("Data da consulta: ");
        Consulta consulta = hospital.buscarConsulta(prontuario, data);
        if (consulta == null) {
            System.out.println("Consulta não encontrada.");
        } else {
            System.out.println(consulta);
        }
    }

    private static void removerConsulta() {
        int prontuario = lerInteiro("Prontuário: ");
        String data = lerTexto("Data da consulta: ");
        if (hospital.removerConsulta(prontuario, data)) {
            System.out.println("Consulta removida.");
        } else {
            System.out.println("Consulta não encontrada.");
        }
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = entrada.nextLine().trim();
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido, digite um número inteiro.");
            }
        }
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return entrada.nextLine().trim();
    }
}
