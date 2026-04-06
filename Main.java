import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ListaAluno listaAluno = new ListaAluno();
        int opcao;

        do {
            System.out.println("===== MENU =====");
            System.out.println("1 - Incluir aluno");
            System.out.println("2 - Buscar aluno");
            System.out.println("3 - Mostrar todos");
            System.out.println("4 - Remover aluno");
            System.out.println("0 - Sair");
            System.out.print("Opcao: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o RGM do aluno: ");
                    int rgm = scanner.nextInt();
                    scanner.nextLine();
                    Aluno novoAluno = new Aluno(rgm);

                    String resposta;
                    do {
                        System.out.print("Digite o nome da disciplina: ");
                        String nomeDisciplina = scanner.nextLine();
                        novoAluno.inserirNaListaDisciplina(new Disciplina(nomeDisciplina));

                        System.out.print("Mais disciplina? (s/n): ");
                        resposta = scanner.nextLine();
                    } while (resposta.equalsIgnoreCase("s"));

                    listaAluno.inserirOrdenada(novoAluno);
                    System.out.println("Aluno inserido com sucesso!\n");
                    break;

                case 2:
                    System.out.print("Digite o RGM para buscar: ");
                    int rgmBusca = scanner.nextInt();
                    Aluno encontrado = listaAluno.buscaSequencial(rgmBusca);

                    if (encontrado != null) {
                        System.out.println("Aluno RGM: " + encontrado.getRGM());
                        System.out.println("Disciplinas:");
                        encontrado.getListaDisciplinaEncadeada().exibir();
                        System.out.println();
                    } else {
                        System.out.println("Aluno nao existe.\n");
                    }
                    break;

                case 3:
                    listaAluno.exibir();
                    break;

                case 4:
                    System.out.print("Digite o RGM para remover: ");
                    int rgmRemover = scanner.nextInt();
                    boolean removido = listaAluno.remover(rgmRemover);

                    if (removido) {
                        System.out.println("Aluno removido com sucesso!");
                        System.out.println("Lista apos remocao:");
                        listaAluno.exibir();
                    } else {
                        System.out.println("Aluno nao encontrado.\n");
                    }
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opcao invalida.\n");
                    break;
            }
        } while (opcao != 0);

        scanner.close();
    }
}
