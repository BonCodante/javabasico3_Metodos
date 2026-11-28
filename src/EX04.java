public class EX04 {
    public static void main(String[] args) {
        System.out.println("15 é positivo? " + ehPositivo(15));
        System.out.println("-4 é positivo? " + ehPositivo(-4));
        System.out.println("0 é positivo? " + ehPositivo(0));
    }

    public static boolean ehPositivo(int numero) {
        return numero > 0;
    }
}
