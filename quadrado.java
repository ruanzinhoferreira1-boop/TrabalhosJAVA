import java.util.Scanner;

public class quadrado {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite o valor do lado: ");
        int lado = scanner.nextInt();

        System.out.println("digite o valor do  outro lado: ");
        int outrolado = scanner.nextInt();

        int resultado = (lado * outrolado) / 2;

        System.out.println("O resultado foi: " + resultado);

    }
}
