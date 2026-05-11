import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int[] num = new int[10];
        int soma = 0, somaPar = 0, somaImpar = 0, Par = 0, Impar = 0;
        int maior = Integer.MIN_VALUE, menor = Integer.MAX_VALUE;// para saber o valor menor e maior

        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o " + (i+1) + "º número: ");
            num[i] = leitor.nextInt();
            soma += num[i];

            if (num[i] > maior) maior = num[i];
            if (num[i] < menor) menor = num[i];

            if (num[i] % 2 == 0) {
                somaPar += num[i];
                Par++;
            } else {
                somaImpar += num[i];
                Impar++;
            }
        }

        System.out.println("Soma: " + soma);
        System.out.println("Média: " + (soma / 10.0));
        System.out.println("Maior: " + maior + " | Menor: " + menor);
        System.out.println("Soma Pares: " + somaPar + " | Soma Ímpares: " + somaImpar);
        System.out.println("Total Pares: " + Par + " | Total Ímpares: " + Impar);
    }
}
