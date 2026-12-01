import java.util.Scanner;

public class mediaIintervalo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o primeiro número (menor): ");
        int num1 = scanner.nextInt();

        System.out.println("Digite o segundo número (maior): ");
        int num2 = scanner.nextInt();

        int soma = 0;
        int quantidade = 0;

        for (int i = num1; i <= num2; i++) {
            soma += i;
            quantidade++;
        }

        double media = (double) soma / quantidade;

        System.out.println("A média aritimetica é: " + media);
    }
}
