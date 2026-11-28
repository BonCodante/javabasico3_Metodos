public class EX011 {
    public static void main(String[] args) {
        double precoProduto = 80.00;
        int quantidade = 3;

        double subtotal = calcularSubtotal(precoProduto, quantidade);
        double desconto = calcularDesconto(subtotal);
        double totalFinal = calcularTotalFinal(subtotal, desconto);

        System.out.printf("Subtotal: R$ %.2f%n", subtotal);
        System.out.printf("Desconto (10%%): R$ %.2f%n", desconto);
        System.out.printf("Total a pagar: R$ %.2f%n", totalFinal);
    }

    public static double calcularSubtotal(double precoUnitario, int quantidade) {
        return precoUnitario * quantidade;
    }

    public static double calcularDesconto(double subtotal) {
        return subtotal * 0.10;
    }

    public static double calcularTotalFinal(double subtotal, double desconto) {
        return subtotal - desconto;
    }
}
