public class EX07 {
    public static void main(String[] args) {
        double numero = 3.5;
        double resultado = quadrado(numero);
        System.out.println("O quadrado de " + numero + " é " + resultado);
    }

    public static double quadrado(double n) {
        return n * n;
    }
}
