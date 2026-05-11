import java.util.Scanner;

public class Exercicio6{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int joao = 0;
        int maria = 0;
        int nulo = 0;

        System.out.println("--- Início da Votação (10 votos) ---");

        // Loop para ler os 10 votos
        for (int i = 1; i <= 10; i++) {
            System.out.print("Voto " + i + ": Digite 1 (João), 2 (Maria) ou outro para Nulo: ");
            int voto = scanner.nextInt();

            if (voto == 1) {
                joao++;
            } else if (voto == 2) {
                maria++;
            } else {
                nulo++;
            }
        }

        // Exibindo o resultado da eleição
        System.out.println("\n--- Resultado Final ---");
        System.out.println("João: " + joao + " votos");
        System.out.println("Maria: " + maria + " votos");
        System.out.println("Nulos: " + nulo + " votos");

        // Determinando o vencedor
        System.out.println("\n--- Vencedor ---");
        if (joao > maria) {
            System.out.println("O vencedor foi João!");
        } else if (maria > joao) {
            System.out.println("A vencedora foi Maria!");
        } else {
            System.out.println("A eleição terminou em empate!");
        }

        scanner.close(); // Fechando o Scanner para evitar vazamento de memória
    }
}