
public class bombaRelogio {
    public static void main(String[] args) throws InterruptedException {
        for (int contador = 30; contador >= 0; contador--) {
            System.out.println(contador);
            Thread.sleep(1000);
        }

        System.out.println("EXPLOSÃO");
    }
}
