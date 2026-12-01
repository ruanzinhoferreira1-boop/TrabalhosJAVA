import java.util.Scanner;
import java.util.Locale;

public class SalarioVendedor {
    public static void main(String[] args) {
        // Define o padrão americano para aceitar ponto (.) em números decimais, se necessário
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        // Definição do salário fixo conforme o enunciado
        double salarioFixo = 5000.00;

        // Entrada de dados
        System.out.print("Digite o número de carros vendidos: ");
        int carrosVendidos = scanner.nextInt();

        System.out.print("Digite o valor total das vendas (R$): ");
        double valorTotalVendas = scanner.nextDouble();

        System.out.print("Digite o valor da comissão fixa por carro vendido (R$): ");
        double comissaoPorCarro = scanner.nextDouble();

        // Processamento (Cálculos)
        double totalComissaoFixa = carrosVendidos * comissaoPorCarro;
        double percentualVendas = valorTotalVendas * 0.05;
        double salarioFinal = salarioFixo + totalComissaoFixa + percentualVendas;

        // Saída de dados detalhada
        System.out.println("\n--- Detalhamento do Pagamento ---");
        System.out.printf("Salário base fixo: R$ %.2f%n", salarioFixo);
        System.out.printf("Quantidade de carros vendidos: %d%n", carrosVendidos);
        System.out.printf("Valor total das vendas: R$ %.2f%n", valorTotalVendas);
        System.out.printf("Total de comissão fixa por carros: R$ %.2f%n", totalComissaoFixa);
        System.out.printf("Percentual (5%%) sobre as vendas: R$ %.2f%n", percentualVendas);
        System.out.printf("SALÁRIO FINAL A PAGAR: R$ %.2f%n", salarioFinal);

        scanner.close();
    }
}