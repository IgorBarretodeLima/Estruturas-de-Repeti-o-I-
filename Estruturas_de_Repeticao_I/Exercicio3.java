import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double total = 0, valor;

        do {
            System.out.print("Digite o valor do produto (ou 0 para finalizar a compra): ");
            valor = leitor.nextDouble();
            total += valor;
        } while (valor != 0);

        System.out.printf("Valor total: R$ %.2f", total);
    }
}
