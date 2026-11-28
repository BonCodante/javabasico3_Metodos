public class EX15 {
    public static void main(String[] args) {
        double peso = 72.5;
        double altura = 1.75;

        double imc = calcularIMC(peso, altura);
        String faixa = classificarIMC(imc);

        System.out.printf("IMC calculado: %.2f (%s)%n", imc, faixa);
    }

    public static double calcularIMC(double peso, double altura) {
        return peso / (altura * altura);
    }

    public static String classificarIMC(double imc) {
        if (imc < 18.5) {
            return "Abaixo do peso";
        } else if (imc < 25.0) {
            return "Peso normal";
        } else if (imc < 30.0) {
            return "Sobrepeso";
        } else {
            return "Obesidade";
        }
    }
}
