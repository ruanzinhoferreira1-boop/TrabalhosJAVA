import java.util.Scanner;
public class idade {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.println("Digite seu nome: ");
        String nome = scanner.nextLine();

        System.out.println("digite sua idade: ");
        int idade = scanner.nextInt();

        System.out.println("seu nome é : " +nome+ " e sua idade é: " + idade);
    }
}
