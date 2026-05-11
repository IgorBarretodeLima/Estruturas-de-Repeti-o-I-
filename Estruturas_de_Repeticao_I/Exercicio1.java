import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        String senhaCorreta = "0404";
        int tentativas = 0;
        boolean acesso = false;

        while (tentativas < 4) {
            System.out.print("Digite a senha: ");
            String senha = leitor.next();

            if (senha.equals(senhaCorreta)) {
                System.out.println("Acesso liberado");
                acesso = true;
                break;
            } else {
                tentativas++;
                System.out.println("Senha incorreta! Tentativa: " + tentativas);
            }
        }

        if (!acesso) {
            System.out.println("Conta bloqueada");
        }
    }
}

