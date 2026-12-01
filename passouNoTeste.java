import java.util.Scanner;
import java.util.Locale;

public class passouNoTeste {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        int aprovados = 0;
        String resposta;

        do {
            double soma = 0;

            for (int i = 1; i <= 6; i++) {
                System.out.print("Digite a " + i + "ª nota do aluno: ");
                double nota = scanner.nextDouble();
                soma += nota;
            }

            double media = soma / 6.0;
            System.out.printf("Média final: %.2f%n", media);

            if (media >= 6.5) {
                aprovados++;
            }

            System.out.print("Calcular a média de outro aluno Sim/Não? ");
            resposta = scanner.next();

        } while (resposta.equalsIgnoreCase("S"));

        System.out.println("Quantidade de alunos aprovados: " + aprovados);

        scanner.close();
    }
}