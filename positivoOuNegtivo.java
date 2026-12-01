import java.util.Scanner;

public class positivoOuNegtivo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um valor positivo ou negativo: ");
        int numero = scanner.nextInt();

        if (numero > 0 ) {
            System.out.println("O numero é positivo");
        } else if (numero < 0) {
            System.out.println("O numero é negativo");
        } else {
            System.out.println("O numero é zero");
        }

    }
}
