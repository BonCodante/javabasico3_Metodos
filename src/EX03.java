public class EX03 {
    public static void main(String[] args) {
        int valor = 8;
        int resultado = dobro(valor);
        System.out.println("O dobro de " + valor + " é: " + resultado);
    }

    public static int dobro(int numero) {
        return numero * 2;
    }
}
