import java.util.Locale;
import java.util.Scanner;

public class notaFiscal {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o nome do produto: ");
        String nomeProduto = scanner.nextLine();

        System.out.println("Digite a quantidade adiquirida: ");
        int quantidade = scanner.nextInt();

        System.out.println("Digite o preço unitário (R$): " );
        double precoUnitario = scanner.nextDouble();

        double valorVenda = quantidade * precoUnitario;
        double imposto = valorVenda * 0.20;

        double percentualDesc;
        if (quantidade <= 5 ) {
            percentualDesc = 2.0;
        } else if (quantidade <= 10) {
            percentualDesc = 3.0;
        } else {
            percentualDesc = 5.0;
        }

        double valorDesc = valorVenda * (percentualDesc / 100);
        double totalPagar = valorVenda - valorDesc;

        System.out.printf("""
        
        ========================================
                      NOTA FISCAL               
        ========================================
        Produto: %s
        Quantidade: %d x R$ %.2f
        ----------------------------------------
        Valor da venda:      R$ %.2f
        Desconto (%.0f%%):      - R$ %.2f
        Imposto (20%%):       R$ %.2f
        ----------------------------------------
        TOTAL A PAGAR:       R$ %.2f
        ========================================
        """,
                nomeProduto,
                quantidade, precoUnitario,
                valorVenda,
                percentualDesc, valorDesc,
                imposto,
                totalPagar
        );
    }
}
