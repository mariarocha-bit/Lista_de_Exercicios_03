import java.util.Scanner;

public class ConversorTemperatura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Você vai digitar a temperatura em qual escala (C/F)? ");
        char escala = sc.next().toUpperCase().charAt(0);

        double temperatura, convertido;

        if (escala == 'C') {
            System.out.print("Digite a temperatura em Celsius: ");
            temperatura = sc.nextDouble();

            convertido = (temperatura * 9 / 5) + 32;

            System.out.printf("Temperatura equivalente em Fahrenheit: %.2f°F%n", convertido);

        } else if (escala == 'F') {
            System.out.print("Digite a temperatura em Fahrenheit: ");
            temperatura = sc.nextDouble();

            convertido = (5.0 / 9.0) * (temperatura - 32);

            System.out.printf("Temperatura equivalente em Celsius: %.2f°C%n", convertido);

        } else {
            System.out.println("Escala inválida! Use 'C' para Celsius ou 'F' para Fahrenheit.");
        }

        sc.close();
    }
}
