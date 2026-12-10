package bytebank_composto;

public class TestaBanco {
    public static void main(String[] args) {
        Cliente paulo = new Cliente();
        paulo.nome = "Paulo Silveira";
        paulo.cpf = "222.222.222-22";
        paulo.profissao = "programador";

        Conta contaDoPaulo = new Conta();
        contaDoPaulo.deposita(100);

        // Associa o cliente Paulo à conta contaDoPaulo
        contaDoPaulo.titular = paulo;

        System.out.println("Nome do titular: " + contaDoPaulo.titular.nome);
        System.out.println("Titular da conta: " + contaDoPaulo.titular);
        System.out.println("Cliente Paulo: " + paulo);
    }
}