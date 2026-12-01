public class contagemRegressiva {
    public static void main(String[] args) {
        for (int contador = 10; contador >= 0; contador--) {
            System.out.println(contador);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {

            }
        }
    }

}
