import java.util.Scanner;

public class DoisMaiores {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o 1° valor:");
        int n1 = scanner.nextInt();
        System.out.println("Digite o 2° valor:");
        int n2 = scanner.nextInt();
        System.out.println("Digite o 3° valor:");
        int n3 = scanner.nextInt();

        int menor;

        if (n1 < n2 && n1 < n3 ) {
            menor = n1;
        } else if (n2 < n1 && n2 < n3){
            menor = n2;
        } else {
            menor = n3;
        }

        int somaDosMaiores = (n1 + n2 + n3) - menor;
        System.out.println("A soma dos maiores foi : " + somaDosMaiores);

        }
    }