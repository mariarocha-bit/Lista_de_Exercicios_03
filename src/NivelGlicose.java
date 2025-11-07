import java.util.Scanner;

public class NivelGlicose {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a quantidade de glicose no sangue (mg/dl): ");
        double glicose = sc.nextDouble();

        System.out.print("Classificação: ");
        if (glicose <= 100.0) {
            System.out.println("Normal");
        } else if (glicose <= 140.0) {
            System.out.println("Elevado");
        } else {
            System.out.println("Diabetes");
        }

        sc.close();
    }
}
