import java.util.Scanner;

public class ArremessoDardo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a distância do primeiro lançamento: ");
        double d1 = sc.nextDouble();

        System.out.print("Digite a distância do segundo lançamento: ");
        double d2 = sc.nextDouble();

        System.out.print("Digite a distância do terceiro lançamento: ");
        double d3 = sc.nextDouble();

        double maior = d1;

        if (d2 > maior) {
            maior = d2;
        }
        if (d3 > maior) {
            maior = d3;
        }

        System.out.printf("MAIOR DISTÂNCIA = %.2f m%n", maior);

        sc.close();
    }
}
