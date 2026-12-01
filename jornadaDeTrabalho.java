import java.util.Scanner;
import java.util.Locale;

public class jornadaDeTrabalho {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o número de horas trabalhadas no mês: ");
        double horasTrabalhadas = scanner.nextDouble();

        System.out.print("Digite o salário por hora: ");
        double salarioHora = scanner.nextDouble();

        final double LIMITE_MENSAL = 160.0;
        double salarioTotal;

        if (horasTrabalhadas <= LIMITE_MENSAL) {
            salarioTotal = horasTrabalhadas * salarioHora;
        } else {
            double horasExtras = horasTrabalhadas - LIMITE_MENSAL;
            double valorHoraExtra = salarioHora * 1.5;
            salarioTotal = (LIMITE_MENSAL * salarioHora) + (horasExtras * valorHoraExtra);
        }

        System.out.printf("O salário total do funcionário é: R$ %.2f%n", salarioTotal);

        scanner.close();
    }
}