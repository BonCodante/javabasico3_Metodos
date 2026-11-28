public class EX14 {
    public static void main(String[] args) {
        int idade = 16;

        if (podeVotar(idade)) {
            System.out.println("Idade " + idade + ": Apto para votar!");
        } else {
            System.out.println("Idade " + idade + ": Ainda não pode votar.");
        }
    }

    public static boolean podeVotar(int idade) {
        return idade >= 16;
    }
}
