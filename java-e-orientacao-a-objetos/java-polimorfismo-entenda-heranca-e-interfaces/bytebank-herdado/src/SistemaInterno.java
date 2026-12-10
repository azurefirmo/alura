public class SistemaInterno {

    private  int senha = 2525;
    public void autentica(Autenticavel fa) {
        boolean autenticou = fa.autentica(this.senha);
        if (autenticou) {
            System.out.println("Acesso autorizado!");
        } else {
            System.out.println("Acesso negado...");
        }
    }
}