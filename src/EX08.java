public class EX08 {
    public static void main(String[] args) {
        System.out.println("Maior entre 10 e 25: " + maiorDeDois(10, 25));
        System.out.println("Maior entre 40 e 15: " + maiorDeDois(40, 15));
    }

    public static int maiorDeDois(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }
}
