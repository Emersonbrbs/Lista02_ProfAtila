import java.util.Scanner;

public class ex10_taboada {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int num;

        System.out.println("==========================================");
        System.out.print("     Informe o numero da taboada: ");
        num = entrada.nextInt();
        System.out.println("==========================================");

        System.out.println("1 X " + num + " = " + 1 * num);
        System.out.println("2 X " + num + " = " + 2 * num);
        System.out.println("3 X " + num + " = " + 3 * num);
        System.out.println("4 X " + num + " = " + 4 * num);
        System.out.println("5 X " + num + " = " + 5 * num);
        System.out.println("6 X " + num + " = " + 6 * num);
        System.out.println("7 X " + num + " = " + 7 * num);
        System.out.println("8 X " + num + " = " + 8 * num);
        System.out.println("9 X " + num + " = " + 9 * num);
        System.out.println("10 X "+ num + " = " + 10 * num);

    }
}