import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InvertendoTudo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] vetor = new String[12];

        for (int i = 0; i < 12; i++) {
            System.out.print("Informe o " + (i + 1) + "º valor: ");
            vetor[i] = scanner.nextLine();
        }

        String[] saida1 = vetor.clone();
        for (int i = 0; i < saida1.length / 2; i++) {
            String temp = saida1[i];
            saida1[i] = saida1[saida1.length - 1 - i];
            saida1[saida1.length - 1 - i] = temp;
        }

        List<String> numeros = new ArrayList<>();
        List<String> letras = new ArrayList<>();

        for (String item : vetor) {
            if (isNumero(item)) {
                numeros.add(item);
            } else {
                letras.add(item);
            }
        }

        inverterLista(numeros);
        inverterLista(letras);

        System.out.println("\nSaída 1: " + String.join(", ", saida1));
        System.out.println("Saída 2: " + String.join(", ", numeros) + " - " + String.join(", ", letras));

        scanner.close();
    }

    public static boolean isNumero(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static void inverterLista(List<String> lista) {
        for (int i = 0; i < lista.size() / 2; i++) {
            String temp = lista.get(i);
            lista.set(i, lista.get(lista.size() - 1 - i));
            lista.set(lista.size() - 1 - i, temp);
        }
    }
}