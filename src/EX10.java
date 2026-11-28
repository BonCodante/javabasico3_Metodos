public class EX10 {
    public static void main(String[] args) {
        System.out.println("Número 8: " + parOuImpar(8));
        System.out.println("Número 13: " + parOuImpar(13));
    }

    public static String parOuImpar(int numero) {
        if (numero % 2 == 0) {
            return "PAR";
        } else {
            return "IMPAR";
        }
    }
}
