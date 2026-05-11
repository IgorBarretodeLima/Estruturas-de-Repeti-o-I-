import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double saldo = 500.00;
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n--- CAIXA ELETRÔNICO ---");
            System.out.println("1-Saque | 2-Depósito | 3-Saldo | 0-Sair");
            opcao = leitor.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Valor do saque: ");
                    double saque = leitor.nextDouble();
                    if (saque > 0 && saque <= saldo) {
                        saldo -= saque;
                        System.out.println("Saque realizado!");
                    } else {
                        System.out.println("Valor inválido ou saldo insuficiente.");
                    }
                    break;
                case 2:
                    System.out.print("Valor do depósito: ");
                    double deposito = leitor.nextDouble();
                    if (deposito > 0) {
                        saldo += deposito;
                        System.out.println("Depósito realizado!");
                    } else {
                        System.out.println("Valor inválido.");
                    }
                    break;
                case 3:
                    System.out.printf("Saldo atual: R$ %.2f\n", saldo);
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}