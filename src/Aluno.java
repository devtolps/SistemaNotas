public class Aluno {
    String nome;
    double[] notas;

    public Aluno(String nome) {
        this.nome = nome;
        this.notas = new double[4];

    }

    public void lancarNota(int posicao, double valor) {
       this.notas[posicao] = valor;

    }

    public double CalcularMedia() {
        double soma = notas[0] + notas[1] + notas[2] + notas[3];
        return soma / 4;
    }

    public String situacao() {
        double media = CalcularMedia();
        if (media >= 7) {
            return "Aprovado !";
        } else if (media >= 5) {
            return "Recuperação !";
        } else {
            return "Reprovado !";
        }


    }


    }
