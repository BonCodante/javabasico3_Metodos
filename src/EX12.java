public class EX12 {
    public static void main(String[] args) {
        double mediaFinal = media(7.5, 6.0, 8.0);
        String resultado = situacao(mediaFinal);

        System.out.printf("Média: %.2f | Situação: %s%n", mediaFinal, resultado);
    }

    public static double media(double n1, double n2, double n3) {
        return (n1 + n2 + n3) / 3.0;
    }

    public static String situacao(double media) {
        if (media >= 7.0) {
            return "Aprovado";
        } else if (media >= 5.0) {
            return "Recuperação";
        } else {
            return "Reprovado";
        }
    }
}
