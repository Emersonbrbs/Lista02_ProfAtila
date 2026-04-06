import java.util.Scanner;

public class ex07_validar_int {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        String text = entrada.nextLine();

        if (text.equals("")) {
            System.out.println("Dado inválido.");
        } else {
            System.out.println(text);
        }
    }
}