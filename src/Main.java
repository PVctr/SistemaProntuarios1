//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import  java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Classe Paciente
class Paciente {
    int id;
    String nome;
    String cpf;
    String dataNascimento;

    public Paciente(int id, String nome, String cpf, String dataNascimento) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Nome: " + nome + ", CPF: " + cpf + ", Nascimento: " + dataNascimento;
    }
}

// Classe Solicitacao
class Solicitacao {
    int id;
    Paciente paciente;
    String dataSolicitacao;
    String solicitadoPor;
    String grauParentesco;

    public Solicitacao(int id, Paciente paciente, String dataSolicitacao, String solicitadoPor, String grauParentesco) {
        this.id = id;
        this.paciente = paciente;
        this.dataSolicitacao = dataSolicitacao;
        this.solicitadoPor = solicitadoPor;
        this.grauParentesco = grauParentesco;
    }

    @Override
    public String toString() {
        return "ID Solicitação: " + id + ", Paciente: " + paciente.nome + ", Solicitado por: " + solicitadoPor + " (" + grauParentesco + "), Data: " + dataSolicitacao;
    }
}

// Classe Retirada
class Retirada {
    int id;
    Solicitacao solicitacao;
    String dataRetirada;
    String retiradoPor;
    String documentoApresentado;

    public Retirada(int id, Solicitacao solicitacao, String dataRetirada, String retiradoPor, String documentoApresentado) {
        this.id = id;
        this.solicitacao = solicitacao;
        this.dataRetirada = dataRetirada;
        this.retiradoPor = retiradoPor;
        this.documentoApresentado = documentoApresentado;
    }

    @Override
    public String toString() {
        return "ID Retirada: " + id + ", Solicitacao ID: " + solicitacao.id + ", Retirado por: " + retiradoPor + ", Documento: " + documentoApresentado + ", Data: " + dataRetirada;
    }
}

// Classe principal
public class Main {
    static Scanner scanner = new Scanner(System.in);
    static List<Paciente> pacientes = new ArrayList<>();
    static List<Solicitacao> solicitacoes = new ArrayList<>();
    static List<Retirada> retiradas = new ArrayList<>();

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n=== Sistema de Prontuários Médicos ===");
            System.out.println("1 - Cadastrar Paciente");
            System.out.println("2 - Listar Pacientes");
            System.out.println("3 - Criar Solicitação");
            System.out.println("4 - Listar Solicitações");
            System.out.println("5 - Registrar Retirada");
            System.out.println("6 - Listar Retiradas");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1 -> cadastrarPaciente();
                case 2 -> listarPacientes();
                case 3 -> criarSolicitacao();
                case 4 -> listarSolicitacoes();
                case 5 -> registrarRetirada();
                case 6 -> listarRetiradas();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    static void cadastrarPaciente() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Data de Nascimento (AAAA-MM-DD): ");
        String data = scanner.nextLine();
        int id = pacientes.size() + 1;
        pacientes.add(new Paciente(id, nome, cpf, data));
        System.out.println("Paciente cadastrado com sucesso!");
    }

    static void listarPacientes() {
        System.out.println("\n--- Lista de Pacientes ---");
        for (Paciente p : pacientes) {
            System.out.println(p);
        }
    }

    static void criarSolicitacao() {
        System.out.print("ID do Paciente: ");
        int idPaciente = Integer.parseInt(scanner.nextLine());
        Paciente paciente = pacientes.stream().filter(p -> p.id == idPaciente).findFirst().orElse(null);
        if (paciente == null) {
            System.out.println("Paciente não encontrado!");
            return;
        }
        System.out.print("Data da Solicitação (AAAA-MM-DD): ");
        String data = scanner.nextLine();
        System.out.print("Solicitado por (nome): ");
        String solicitadoPor = scanner.nextLine();
        System.out.print("Grau de parentesco (ou 'Próprio paciente'): ");
        String grau = scanner.nextLine();
        int id = solicitacoes.size() + 1;
        solicitacoes.add(new Solicitacao(id, paciente, data, solicitadoPor, grau));
        System.out.println("Solicitação criada com sucesso!");
    }

    static void listarSolicitacoes() {
        System.out.println("\n--- Lista de Solicitações ---");
        for (Solicitacao s : solicitacoes) {
            System.out.println(s);
        }
    }

    static void registrarRetirada() {
        System.out.print("ID da Solicitação: ");
        int idSolicitacao = Integer.parseInt(scanner.nextLine());
        Solicitacao sol = solicitacoes.stream().filter(s -> s.id == idSolicitacao).findFirst().orElse(null);
        if (sol == null) {
            System.out.println("Solicitação não encontrada!");
            return;
        }
        System.out.print("Data da Retirada (AAAA-MM-DD): ");
        String data = scanner.nextLine();
        System.out.print("Retirado por (nome): ");
        String retiradoPor = scanner.nextLine();
        System.out.print("Documento apresentado: ");
        String doc = scanner.nextLine();
        int id = retiradas.size() + 1;
        retiradas.add(new Retirada(id, sol, data, retiradoPor, doc));
        System.out.println("Retirada registrada com sucesso!");
    }

    static void listarRetiradas() {
        System.out.println("\n--- Lista de Retiradas ---");
        for (Retirada r : retiradas) {
            System.out.println(r);
        }
    }
}




