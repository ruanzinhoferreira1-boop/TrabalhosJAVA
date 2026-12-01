public class naoConteComigo {
    public static void main(String[] args) {
        // Laço externo: controla o primeiro número (de 1 até 20)
        for (int i = 1; i <= 20; i++) {
            System.out.print("(" + i + ", ");

            // Laço interno: imprime os números de 1 até 10
            for (int j = 1; j <= 10; j++) {
                System.out.print(j);

                // Adiciona espaço entre os números, mas não após o 10
                if (j < 10) {
                    System.out.print(" ");
                }
            }

            // Fecha o parêntese e quebra a linha
            System.out.println(")");
        }
    }
}