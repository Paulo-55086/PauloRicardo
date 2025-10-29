import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] notas = new double[8]; // Array para armazenar as 8 notas
        double[] mediasBimestrais = new double[4];
        double[] mediasSemestrais = new double[2];
        double mediaFinal;

        // Entrada das 8 notas
        System.out.println("Digite as 8 notas do aluno:");
        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = input.nextDouble();
        }

        // Cálculo das médias bimestrais (cada 2 notas)
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[i*2] + notas[i*2 + 1]) / 2;
        }

        // Cálculo das médias semestrais (cada 4 notas)
        for (int i = 0; i < 2; i++) {
            mediasSemestrais[i] = (mediasBimestrais[i*2] + mediasBimestrais[i*2 + 1]) / 2;
        }

        // Cálculo da média final (média das médias semestrais)
        mediaFinal = (mediasSemestrais[0] + mediasSemestrais[1]) / 2;

        // Exibição dos resultados
        System.out.println("\n===== Resultados =====");
        for (int i = 0; i < 4; i++) {
            System.out.printf("Média Bimestre %d: %.2f%n", i + 1, mediasBimestrais[i]);
        }
        for (int i = 0; i < 2; i++) {
            System.out.printf("Média Semestre %d: %.2f%n", i + 1, mediasSemestrais[i]);
        }
        System.out.printf("Média Final do Ano: %.2f%n", mediaFinal);

        input.close();
    }
}

