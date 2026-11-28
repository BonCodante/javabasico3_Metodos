public class EX17 {
    public static void main(String[] args) {
        System.out.println("Soma de 2 números: " + somar(10, 20));
        System.out.println("Soma de 4 números: " + somar(5, 10, 15, 20));
        System.out.println("Soma de nenhum número: " + somar());
    }

    public static int somar(int... valores) {
        int soma = 0;

        for (int numero : valores) {
            soma += numero;
        }

        return soma;
    }
}
