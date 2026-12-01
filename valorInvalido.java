import java.util.Scanner;

public class valorInvalido {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um valor:");
        int v1 = scanner.nextInt();
        System.out.println("Digite outro valor:");
        int v2 = scanner.nextInt();

        while (v2 <=0) {
            System.out.println("Valor invalido! O segundo valor deve ser maior que zero.");
            System.out.println("Digite novamente o segundo valor");
            v2 = scanner.nextInt();
        }

        int resultado = v1 / v2;
        System.out.println("O resultado da divisão foi: " + resultado);

    }
}
