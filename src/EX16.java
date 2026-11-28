public class EX16 {
    public static void main(String[] args) {
        imprimir("Aprendendo sobrecarga em Java");
        imprimir(2026);
        imprimir(99.95);
    }

    public static void imprimir(String texto) {
        System.out.println("[Texto]: " + texto);
    }

    public static void imprimir(int numero) {
        System.out.println("[Inteiro]: " + numero);
    }

    public static void imprimir(double decimal) {
        System.out.println("[Decimal]: " + decimal);
    }
}
