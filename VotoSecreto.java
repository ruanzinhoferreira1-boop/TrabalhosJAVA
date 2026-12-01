import java.util.Scanner;

public class VotoSecreto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Leitura do total de eleitores
        System.out.print("Digite o número total de eleitores: ");
        int totalEleitores = scanner.nextInt();

        // Leitura dos percentuais de cada categoria
        System.out.print("Digite o percentual de votos brancos (%): ");
        double percBrancos = scanner.nextDouble();

        System.out.print("Digite o percentual de votos válidos (%): ");
        double percValidos = scanner.nextDouble();

        System.out.print("Digite o percentual de votos nulos (%): ");
        double percNulos = scanner.nextDouble();

        // Cálculo da quantidade absoluta de votos
        double votosBrancos = (percBrancos / 100.0) * totalEleitores;
        double votosValidos = (percValidos / 100.0) * totalEleitores;
        double votosNulos = (percNulos / 100.0) * totalEleitores;

        // Exibição dos resultados
        System.out.printf("\nQuantidade de votos brancos: %.0f\n", votosBrancos);
        System.out.printf("Quantidade de votos nulos: %.0f\n", votosNulos);
        System.out.printf("Quantidade de votos válidos: %.0f\n", votosValidos);

        scanner.close();
    }
}