import java.util.Scanner;

public class avaliaçãoNotas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] numeros = new double[4];
        double soma = 0;

        for (int i = 0; i < 4; i++) {
            System.out.println("Digite a " + (i + 1) + "° nota");
            numeros[i] = scanner.nextDouble();
            soma += numeros[i];
        }

        double media = soma / 4;

        System.out.println("\nNotas do semestre: ");
        for (int i = 0; i < 4; i++) {
            System.out.println(numeros[i] + " ");
        }

        System.out.println("\nMedia do semestre: " + media);

        if (media >= 6.0) {
            System.out.println("PARABÉNS! você foi aprovado");
        } else {
            System.out.println("Infelizmente você foi reprovado, estude mais um pouco.");
        }
    }
}
