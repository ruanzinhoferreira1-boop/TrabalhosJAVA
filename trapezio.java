import java.util.Scanner;

public class trapezio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("valor da  base maior: ");
        int basemaior = scanner.nextInt();

        System.out.println("valor da  base menor: ");
        int basemenor = scanner.nextInt();

        System.out.println("valor da altura");
        int altura = scanner.nextInt();

        int resultado = (basemaior * basemenor) * altura / 2;

        System.out.println("O resultado foi: " + resultado);
    }
}
