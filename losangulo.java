import java.util.Scanner;
public class losangulo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o valor da diagonal maior: ");
        int diagonalmaior = scanner.nextInt();

        System.out.println("Digite o valor da diagonal menor: ");
        int diagonalmenor = scanner.nextInt();

        int resultado = (diagonalmaior * diagonalmenor) / 2;

        System.out.println("O resultado foi: " + resultado);

    }
}
