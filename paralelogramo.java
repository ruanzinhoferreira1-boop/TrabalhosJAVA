import java.util.Scanner;

public class paralelogramo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("valor da base: ");
        int base = scanner.nextInt();

        System.out.println("valor da altura: ");
        int altura = scanner.nextInt();

        int resultado = (base * altura);
        System.out.println("o resultado foi :" + resultado);
    }
}
