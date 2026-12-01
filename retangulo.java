import java.util.Scanner;
public class retangulo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a valor da base: ");
        int base = scanner.nextInt();

        System.out.println("digite o valor da altura: ");
        int altura = scanner.nextInt();

        int resultado = (base * altura);

        System.out.println("O resultado foi: " + resultado);



    }
}
