public class EX09 {
    public static void main(String[] args) {
        String mensagem = saudacao("Guilherme");
        System.out.println(mensagem);
    }

    public static String saudacao(String nome) {
        return "Bem-vindo(a) ao sistema, " + nome + "!";
    }
}
