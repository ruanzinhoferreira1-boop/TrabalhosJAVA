import java.util.Scanner;

public class circulo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        float pi = 3.14f;

        System.out.println("Digite o valor do raio: ");
        float raio = scanner.nextInt();

        float raioaoquadrado = raio * raio;

        float resultado = pi * raioaoquadrado;
        System.out.println("A = " + resultado);

    }
}
