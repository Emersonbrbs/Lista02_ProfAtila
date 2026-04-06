import java.util.Scanner;

public class ex4_1_dois_logins {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        String usu;
        String senha;

        System.out.print("Digite seu nome de usuário: ");
        usu = entrada.nextLine();

        System.out.print("Digite sua senha: ");
        senha = entrada.nextLine();

        if (usu.equalsIgnoreCase("atila") && senha.equals("12345")) {
            System.out.print("Bem vindo Atila!");

        } else if (usu.equalsIgnoreCase("olivi") && senha.equals("54321")) {
            System.out.print("Bem vindo Olivi!");

        } else {
            System.out.print("Usuário ou senha não conferem");
        }
    }
}