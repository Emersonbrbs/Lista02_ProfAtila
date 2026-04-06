import java.util.Scanner;

public class ex06_validar_str {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite algo: ");
        String text = entrada.nextLine();


        if (text.equals(" ")) {
            System.out.print("Dado inválido.");

        } else{
            System.out.print(text);
        }

    }

}