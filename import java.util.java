import java.util.Scanner;

public class ConversaoTemperatura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Entrada da temperatura em Celsius
            System.out.print("Digite a temperatura em Celsius: ");
            double celsius = scanner.nextDouble();

            // Conversão para Fahrenheit
            double fahrenheit = (celsius * 9 / 5) + 32;

            // Exibição do resultado
            System.out.printf("A temperatura em Fahrenheit é: %.2f°F\n", fahrenheit);

        } catch (Exception e) {
            System.out.println("Erro: Entrada inválida. Digite um número.");
        } finally {
            scanner.close();
        }
    }
}
