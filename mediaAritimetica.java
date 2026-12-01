import java.util.Scanner;

public class mediaAritimetica {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] numeros = new double[10];
        double soma = 0;

        for (int i = 0; i < 10; ++i ) {
            System.out.println("Digite o " + (i+1) + "° valor:" );
            numeros[i] = scanner.nextDouble();
            soma += numeros[i];
        }

        double media = soma / 10;

        System.out.println("\nNúmeros informados: ");
        for (int i = 0; i < 10; i++) {
            System.out.println(numeros[i] + " ");
        }

        System.out.println("Media aritimetica:" + media);
    }
}
