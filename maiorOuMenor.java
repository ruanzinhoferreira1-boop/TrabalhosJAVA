import java.util.Scanner;

public class maiorOuMenor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um valor:");
        int n1 = scanner.nextInt();
        System.out.println("Digite outro valor");
        int n2 = scanner.nextInt();
        System.out.println("Digite mais um valor:");
        int n3 = scanner.nextInt();
        System.out.println("Digite só mais um valor:");
        int n4 = scanner.nextInt();

        int maior = n1;

        if (n2 > maior) {
            maior = n2;
        }
        if (n3 > maior) {
            maior = n3;
        }
        if (n4 > maior) {
            maior = n4;
        }

        System.out.println("O maior valor é : " + maior);

        }
    }

