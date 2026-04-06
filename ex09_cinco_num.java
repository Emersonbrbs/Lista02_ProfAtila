
import java.util.Scanner;

public class ex09_cinco_num {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o primeiro numero: ");
        int num1 = entrada.nextInt();

        System.out.print("Digite o segundo numero: ");
        int num2 = entrada.nextInt();

        System.out.print("Digite terceiro numero: ");
        int num3 = entrada.nextInt();

        System.out.print("Digite quarto numero: ");
        int num4 = entrada.nextInt();

        System.out.print("Digite o quinto numero: ");
        int num5 = entrada.nextInt();

        System.out.println(num1);
        System.out.println(num2);
        System.out.println(num3);
        System.out.println(num4);
        System.out.println(num5);

    }
}