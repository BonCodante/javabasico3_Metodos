public class EX13 {
    public static void main(String[] args) {
        double celsius = 25.0;
        double fahrenheit = converterCelsius(celsius);

        System.out.println("A temperatura de " + celsius + "°C equivale a " + fahrenheit + "°F.");
    }

    public static double converterCelsius(double celsius) {
        return (celsius * 1.8) + 32;
    }
}
