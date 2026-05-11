import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        for (int i = 1; i <= 4; i++) {
            System.out.println("\n--- Aluno " + i + " ---");
            double soma = 0;
            for (int j = 1; j <= 4; j++) {
                System.out.print("Nota " + j + ": ");
                soma += leitor.nextDouble();
            }
            double mf = soma / 4;

            if (mf >= 7) System.out.println("Média: " + mf + " -> Aprovado");
            else if (mf >= 5) System.out.println("Média: " + mf + " -> Recuperação");
            else System.out.println("Média: " + mf + " -> Reprovado");
        }
    }
}
