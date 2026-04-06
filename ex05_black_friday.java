import java.util.Scanner;

public class ex05_black_friday {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("      Descontos de Black Friday");
        System.out.println("==========================================");

        System.out.println("Código Metodo de Pagamento	Desconto (%)");
        System.out.println("1. À vista (em espécie)           10%");
        System.out.println("2. Cartão de débito                5%");
        System.out.println("3. Cartão de crédito               3%");
        System.out.println("4. PIX                            7.5%");

        System.out.println("==========================================");

        double mult;
        int metodo;
        double valor;
        double desc;
        double valorfinal;

        System.out.println("Qual o valor da compra? ");
        valor = entrada.nextInt();

        System.out.println("Qual método de pagamento? ");
        metodo = entrada.nextInt();


        if (metodo == 1){
            desc = 10;

            valorfinal = valor - (desc * valor) / 100;

            System.out.printf("O valor final da compra é de: %.2f R$.\n", valorfinal);

        } else if (metodo == 2){
            desc = 5;

            valorfinal = valor - (desc * valor) / 100;

            System.out.printf("O valor final da compra é de: %.2f R$.\n", valorfinal);

        } else if (metodo == 3){
            desc = 3;

            valorfinal = valor - (desc * valor) / 100;

            System.out.printf("O valor final da compra é de: %.2f R$.\n", valorfinal);

        } else if (metodo == 4){
            desc = 7.5;

            valorfinal = valor - (desc * valor) / 100;

            System.out.printf("O valor final da compra é de: %.2f R$.\n", valorfinal);

        } else {
            System.out.println("Opção inválida.");
        }

    }
}
