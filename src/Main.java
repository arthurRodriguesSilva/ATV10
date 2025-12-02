import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AlunoDAO alunoDAO = new AlunoDAO();
        ProfessoresDAO profDAO = new ProfessoresDAO();

        int opcao = 0;

        do {

            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1 - Gerenciar ALUNOS");
            System.out.println("2 - Gerenciar PROFESSORES");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Entrada inválida!");
                continue;
            }

            switch (opcao) {
                case 1:
                    menuAluno(sc, alunoDAO);
                    break;

                case 2:
                    menuProfessor(sc, profDAO);
                    break;

                case 0:
                    System.out.println("Saindo... Até mais!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }

    // ============================================================
    // MENU ALUNO
    // ============================================================
    public static void menuAluno(Scanner sc, AlunoDAO dao) {

        int op = 0;

        do {
            System.out.println("\n=== MENU ALUNO ===");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Deletar");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");

            try {
                op = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println( "Entrada inválida!");
                continue;
            }

            switch (op) {

                case 1: // CREATE
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    dao.inserir(new Aluno(nome, email));
                    break;

                case 2: // READ
                    System.out.println("\n--- LISTA DE ALUNOS ---");
                    for (Aluno a : dao.listar()) {
                        System.out.println(a.getId() + " - " + a.getNome() + " - " + a.getEmail());
                    }
                    break;

                case 3: // UPDATE
                    try {
                        System.out.print("ID do aluno: ");
                        int idAlt = Integer.parseInt(sc.nextLine());

                        System.out.print("Novo nome: ");
                        String novoNome = sc.nextLine();

                        System.out.print("Novo email: ");
                        String novoEmail = sc.nextLine();

                        dao.atualizar(new Aluno(idAlt, novoNome, novoEmail));

                    } catch (Exception e) {
                        System.out.println("ID inválido!");
                    }
                    break;

                case 4: // DELETE
                    try {
                        System.out.print("ID do aluno: ");
                        int idDel = Integer.parseInt(sc.nextLine());
                        dao.deletar(idDel);
                    } catch (Exception e) {
                        System.out.println("ID inválido!");
                    }
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (op != 0);
    }

    // ============================================================
    // MENU PROFESSOR
    // ============================================================
    public static void menuProfessor(Scanner sc, ProfessoresDAO dao) {

        int op = 0;

        do {
            System.out.println("\n=== MENU PROFESSOR ===");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Deletar");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");

            try {
                op = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Entrada inválida!");
                continue;
            }

            switch (op) {

                case 1: // CREATE
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("CPF: ");
                    String cpf = sc.nextLine();

                    System.out.print("Estado: ");
                    String estado = sc.nextLine();

                    System.out.print("Cidade: ");
                    String cidade = sc.nextLine();

                    System.out.print("Estado Civil: ");
                    String estadoCivil = sc.nextLine();

                    System.out.print("Salário: ");
                    double salario = Double.parseDouble(sc.nextLine());

                    dao.inserir(new Professores(nome, cpf, estado, cidade, estadoCivil, salario));
                    break;

                case 2: // READ
                    System.out.println("\n--- LISTA DE PROFESSORES ---");
                    for (Professores p : dao.listar()) {
                        System.out.println(
                                p.getId() + " - " +
                                        p.getNome() + " - " +
                                        p.getCpf() + " - " +
                                        p.getEstado() + " - " +
                                        p.getCidade() + " - " +
                                        p.getEstado_civil() + " - R$" +
                                        p.getSalario()
                        );
                    }
                    break;

                case 3: // UPDATE
                    try {
                        System.out.print("ID do professor: ");
                        int idAlt = Integer.parseInt(sc.nextLine());

                        System.out.print("Novo nome: ");
                        String novoNome = sc.nextLine();

                        System.out.print("Novo CPF: ");
                        String novoCpf = sc.nextLine();

                        System.out.print("Novo Estado: ");
                        String novoEstado = sc.nextLine();

                        System.out.print("Nova Cidade: ");
                        String novaCidade = sc.nextLine();

                        System.out.print("Novo Estado Civil: ");
                        String novoEC = sc.nextLine();

                        System.out.print("Novo Salário: ");
                        double novoSalario = Double.parseDouble(sc.nextLine());

                        dao.atualizar(new Professores(idAlt, novoNome, novoCpf, novoEstado, novaCidade, novoEC, novoSalario));

                    } catch (Exception e) {
                        System.out.println("Erro ao atualizar");
                    }
                    break;

                case 4: // DELETE
                    try {
                        System.out.print("ID do professor: ");
                        int idDel = Integer.parseInt(sc.nextLine());
                        dao.deletar(idDel);
                    } catch (Exception e) {
                        System.out.println("ID inválido!");
                    }
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (op != 0);
    }
}
