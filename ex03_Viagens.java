import java.util.Scanner;


public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);

    System.out.print("Qual a distância da sua viagem em (KM)? ");
    double dist = entrada.nextDouble();

    double mult;
    double preco;

    if ( dist > 200 ){
        mult = 0.45;

    } else {
        mult = 0.50;

    }

    preco = dist * mult;

    System.out.print("O preço da sua viagem de " + dist + "KM é de " + preco + "R$" );



}