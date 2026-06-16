import java.util.ArrayList;
import java.util.Scanner;

public class SistemaNotas {
    public static void main(String[]args) {
        Scanner teclado = new Scanner(System.in);
        ArrayList<Aluno> alunos = new ArrayList<>();
        int opcao;

        do {
            exibirMenu();
            opcao = teclado.nextInt();
            teclado.nextLine(); //limpar o buffer

            switch (opcao) {
                case 1:
                    //Cadastrar Aluno
                    System.out.println("Nome do aluno: ");
                    String nome = teclado.nextLine();
                    Aluno novoAluno = new Aluno(nome);
                    alunos.add(novoAluno);
                    System.out.println("Aluno " + nome + " cadastrado com sucesso!");
                    break;
                case 2:
                    //Lançar Notas
                    if(alunos.isEmpty()) {
                        System.out.println("Nenhum aluno cadastrado.");
                    }else {
                        System.out.println("\nAlunos:");
                        for (int i = 0; i <alunos.size(); i ++) {
                            System.out.println(i + " - " + alunos.get(i).nome);
                        }
                        System.out.print("Escolha o índice do aluno: ");
                        int indice = teclado.nextInt();

                        if(indice >=0 && indice < alunos.size()) {
                            System.out.print("Qual nota lançar (1 a 4)? ");
                            int posicao = teclado.nextInt();

                            if(posicao >=1 && posicao <=4) {
                                System.out.println("Valor da nota");
                                double valor = teclado.nextDouble();
                                teclado.nextLine();
                                alunos.get(indice).lancarNota(posicao -1,valor);
                                System.out.println("Nota lançada com sucesso ! ");
                            }else {
                                System.out.println("Posição Inválida! ");
                            }
                        }
                    }
                    break;
                case 3:
                    if (alunos.isEmpty()) {
                        System.out.println("Nenhum aluno cadastrado.");
                    }else{
                        System.out.println("\n ====ALUNOS CADASTRADOS====");
                        for (int i = 0; i <alunos.size(); i++) {
                            Aluno a = alunos.get (i);
                            System.out.println("\nAluno: "  + a.nome);
                            System.out.println("Notas: " +a.notas[0] + " | " +a.notas[1]+ " | " +a.notas[2] + " | " +a.notas[3]);
                            System.out.println("Média: " +a.CalcularMedia());
                            System.out.println("Situação : "+ a.situacao());
                        }
                    }
                    //Listar todos os alunos
                    break;
                case 4:
                    if (alunos.isEmpty()) {
                        System.out.println("Nenhum aluno cadastrado. " );
                    }else{
                        System.out.println("Nome do aluno: ");
                        String busca = teclado.nextLine();
                        boolean encontrado = false;

                        for (int i = 0; i <alunos.size(); i ++){
                            Aluno a =  alunos.get(i);
                            if (a.nome.equals(busca)) {
                                System.out.println("Aluno: " + a.nome);
                                System.out.println("Notas: " + a.notas[0] + " | " + a.notas[1] + " | " + a.notas[2] + " | " + a.notas[3]);
                                System.out.println("Média: " + a.CalcularMedia());
                                System.out.println("Situação: " + a.situacao());
                                encontrado=true;
                            }
                        }

                        if (!encontrado) {
                            System.out.println("Aluno não encontrado.");

                        }
                    }
                    //buscar aluno por nome
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção Inválida");
                    }

            }while (opcao != 0);
        }
        public static void exibirMenu() {
        System.out.println("\n====SISTEMA DE NOTAS====");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Lançar nota");
            System.out.println("3 - Listar todos os alunos");
            System.out.println("4 - Buscar aluno por nome");
            System.out.println("0 - SAIR");
            System.out.print("Escolha uma opção: ");
    }
}
