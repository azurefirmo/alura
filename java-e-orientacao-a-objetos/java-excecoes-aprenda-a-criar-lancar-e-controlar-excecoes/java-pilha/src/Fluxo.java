public class Fluxo {

    public static void main(String[] args) {

        System.out.println("Início do método Main...");
        try {
            metodo1();
        } catch (Exception e) {
            String msg = e.getMessage();
            System.out.println("Exceção: " + msg);
            e.printStackTrace();
        }
        System.out.println("Fim do método Main.");
    }

    private static void metodo1() {
        System.out.println("Início do método 1...");
        metodo2();
        System.out.println("Fim do método 1.");
    }

    private static void metodo2() {
        System.out.println("Início do método 2...");
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
            int a = i / 0;
            // Conta c = null;
            // c.deposita();

        }
        System.out.println("Fim do método 2.");
    }
}