import java.util.Scanner;

public class ReajusteSalarial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o salário atual: R$ ");
        double salario = sc.nextDouble();

        double percentual;

        if (salario <= 1000.0) {
            percentual = 20.0;
        } else if (salario <= 3000.0) {
            percentual = 15.0;
        } else if (salario <= 8000.0) {
            percentual = 10.0;
        } else {
            percentual = 5.0;
        }

        double aumento = salario * (percentual / 100);
        double novoSalario = salario + aumento;

        System.out.printf("Novo salário: R$ %.2f%n", novoSalario);
        System.out.printf("Aumento: R$ %.2f%n", aumento);
        System.out.printf("Porcentagem: %.0f%%%n", percentual);

        sc.close();
    }
}
