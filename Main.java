import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ListaAluno listaAluno = new ListaAluno();
        int opcao;

        do {
            System.out.println("\n========================================");
            System.out.println("          SISTEMA ACADÊMICO             ");
            System.out.println("========================================");
            System.out.println("  [1] Incluir Aluno");
            System.out.println("  [2] Buscar Aluno");
            System.out.println("  [3] Mostrar Todos");
            System.out.println("  [4] Remover Aluno");
            System.out.println("  [0] Sair");
            System.out.println("========================================");
            System.out.print("Escolha uma opção: ");

            // Tratamento básico para evitar erro se o usuário digitar letras
            while (!scanner.hasNextInt()) {
                System.out.println("Por favor, digite um número válido.");
                scanner.next();
            }
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer após ler o inteiro

            System.out.println("----------------------------------------");

            switch (opcao) {
                case 1:
                    System.out.print("Digite o RGM do aluno: ");
                    int rgm = scanner.nextInt();
                    scanner.nextLine();

                    if (listaAluno.buscaBinaria(rgm) != null) {
                        System.out.println("\n[!] ERRO: RGM já cadastrado.");
                        break;
                    }

                    Aluno novoAluno = new Aluno(rgm);
                    String resposta;
                    do {
                        System.out.print("Nome da disciplina: ");
                        String nomeDisciplina = scanner.nextLine();
                        novoAluno.inserirNaListaDisciplina(new Disciplina(nomeDisciplina));

                        System.out.print("Adicionar outra? (s/n): ");
                        resposta = scanner.nextLine();
                    } while (resposta.equalsIgnoreCase("s"));

                    listaAluno.inserirOrdenada(novoAluno);
                    System.out.println("\n Aluno inserido com sucesso!");
                    break;

                case 2:
                    System.out.print("Digite o RGM para busca: ");
                    int rgmBusca = scanner.nextInt();
                    scanner.nextLine();
                    Aluno encontrado = listaAluno.buscaBinaria(rgmBusca);

                    if (encontrado != null) {
                        System.out.println("\n--- DADOS DO ALUNO ---");
                        System.out.println("RGM: " + encontrado.getRGM());
                        System.out.print("Disciplinas: ");
                        encontrado.getListaDisciplinaEncadeada().exibir();
                    } else {
                        System.out.println("\n[!] Aluno não encontrado.");
                    }
                    break;

                case 3:
                    System.out.println("--- LISTA COMPLETA ---");
                    listaAluno.exibir();
                    break;

                case 4:
                    System.out.print("Digite o RGM para remover: ");
                    int rgmRemover = scanner.nextInt();
                    scanner.nextLine();

                    if (listaAluno.remover(rgmRemover)) {
                        System.out.println("\n Aluno removido com sucesso!");
                    } else {
                        System.out.println("\n[!] Aluno não encontrado.");
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("[!] Opção inválida!");
                    System.out.println("----------------------------------------");
                    System.out.println("Pressione ENTER para continuar...");
                    scanner.nextLine();
                    break;
            }

        } while (opcao != 0);

        scanner.close();
    }
}