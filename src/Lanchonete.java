import java.util.Scanner;

public class Lanchonete {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("CÓDIGO | PRODUTO         | PREÇO");
        System.out.println("1      | Cachorro-quente | R$ 5.00");
        System.out.println("2      | Refrigerante     | R$ 3.50");
        System.out.println("3      | Cheeseburger     | R$ 4.80");
        System.out.println("4      | Suco natural     | R$ 8.90");
        System.out.println("5      | Salada de frutas | R$ 7.32");
        System.out.println();

        System.out.print("Digite o código do produto: ");
        int codigo = sc.nextInt();

        System.out.print("Digite a quantidade comprada: ");
        int quantidade = sc.nextInt();

        double preco;

        switch (codigo) {
            case 1:
                preco = 5.00;
                break;
            case 2:
                preco = 3.50;
                break;
            case 3:
                preco = 4.80;
                break;
            case 4:
                preco = 8.90;
                break;
            case 5:
                preco = 7.32;
                break;
            default:
                System.out.println("Código inválido!");
                sc.close();
                return;
        }

        double total = preco * quantidade;

        System.out.printf("Valor total a pagar: R$ %.2f%n", total);

        sc.close();
    }
}
