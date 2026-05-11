public class Exercicio4 {
    public static void main(String[] args) {
        int soma = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0) soma += i;
        }
        System.out.println("Soma dos múltiplos de 3: " + soma);
    }
}
