public class Alturas {
    public static void main(String[] args) {
        int anacleto = 150;   // 1,50 metro em centímetros
        int felisberto = 110; // 1,10 metro em centímetros
        int anos = 0;

        while (felisberto <= anacleto) {
            anacleto += 2;
            felisberto += 3;
            anos++;
        }

        System.out.println("Serão necessários " + anos + " anos para que Felisberto seja maior que Anacleto.");
    }
}