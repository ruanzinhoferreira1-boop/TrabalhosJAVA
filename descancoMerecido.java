import java.util.Scanner;

public class descancoMerecido {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o codigo do trabalhador: ");
        int codigo = scanner.nextInt();

        System.out.println("Digit sua data de nascimento: ");
        int dataNasci = scanner.nextInt();

        System.out.println("Digite em que ano entrou na empresa: ");
        int anoIngressado = scanner.nextInt();

        System.out.println("Digite a ano atual: ");
        int anoAtual = scanner.nextInt();

        int idade = dataNasci - anoAtual;
        int tempoTrabalhado = anoAtual - anoIngressado;

        System.out.println("Código do trabalhador" + codigo);
        System.out.println("Idade: " + idade + "anos");
        System.out.println("Tempo trabalhado: " + tempoTrabalhado + "anos");

        if (idade >= 65 || tempoTrabalhado >= 30 || idade>= 60 && tempoTrabalhado >= 25) {
            System.out.println("Requerer aposentadoria");
        } else {
            System.out.println("Não requerer");
        }
    }
}
