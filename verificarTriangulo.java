import java.util.Scanner;

public class verificarTriangulo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[] lados = new double[3];

        for (int i = 0; i < 3; ++i) {
            System.out.println("Digite o valor do " + (i + 1) + "° lado: ");
            lados[i] = scanner.nextDouble();
        }

        if (lados[0] < lados[1] + lados[2] &&lados[1] < lados[0] + lados[2] && lados[2] < lados[0] + lados[1]) {
            System.out.println("Esses valores podem formar um triangulo!");
        } else {
            System.out.println("Esses valores não podem formar um triangulo!");
        }

    }
}
