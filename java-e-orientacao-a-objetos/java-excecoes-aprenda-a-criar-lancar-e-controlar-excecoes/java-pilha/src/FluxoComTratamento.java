public class FluxoComTratamento {

    public static void main(String[] args) {

        System.out.println("Início do método Main...");
        try {
            metodo1();
        } catch (ArithmeticException | NullPointerException e) {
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
        metodo2();
        System.out.println("Fim do método 2.");
    }
}