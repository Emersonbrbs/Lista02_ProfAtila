import java.util.Scanner;

public class ex02_maior_Menor {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o primeiro numero: ");
        double n1 = entrada.nextDouble();

        System.out.print("Digite o segundo numero: ");
        double n2 = entrada.nextDouble();

        System.out.print("Digite o terceiro numero: ");
        double n3 = entrada.nextDouble();

        double maior = n1;
        double menor = n1;
        double soma ;
        double media;

        System.out.println("==========================================");

        System.out.println("num1 = " + n1 + "	num2 = " + n2 + "	num3 = " + n3);

        System.out.println("==========================================");

        //==============================================

        //Maior numero:

        if (n1 > n2 && n1 > n3){
            maior = n1;

        }else if (n2 > n1 && n2 > n3){
            maior = n2;

        }else if (n3 > n1 && n3 > n2){
            maior = n3;
        }

        System.out.println("Maior = " + maior);
        //==============================================

        //Menor numero:

        if (n1 < n2 && n1 < n3){
            maior = n1;

        }else if (n2 < n1 && n2 < n3){
            maior = n2;

        }else if (n3 < n1 && n3 < n2){
            maior = n3;
        }

        System.out.println("Menor = " + menor);

        //==============================================

        //Soma:

        soma = (n1 + n2 + n3);

        System.out.println("Soma = " + soma);

        //==============================================

        //Média:

        media = (soma / 3);

        System.out.println("Média = " + media);

        //==============================================






    }
}
