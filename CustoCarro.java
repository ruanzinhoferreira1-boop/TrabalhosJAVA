import java.util.Scanner;
import java.util.Locale;

public class CustoCarro {
    public static void main(String[] args) {
        // Garante que o programa aceite ponto (.) como separador decimal
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o custo de fábrica do carro: ");
        double custoFabrica = scanner.nextDouble();

        double valorDistribuidor = custoFabrica * 0.28;
        double valorImpostos = custoFabrica * 0.45;
        double custoFinal = custoFabrica + valorDistribuidor + valorImpostos;

        System.out.printf("O custo final ao consumidor é: R$ %.2f%n", custoFinal);

        scanner.close();
    }
}