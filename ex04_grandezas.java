import java.util.Scanner;

public class ex04_grandezas {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("      CÁLCULO DE GRANDEZAS ELÉTRICAS");
        System.out.println("==========================================");

        System.out.println("1. Tensão       (em Volt)");
        System.out.println("2. Resistência  (em Ohm)");
        System.out.println("3. Corrente     (em Ampére)");
        System.out.println("4. Sair do programa");

        System.out.println("==========================================");

        double result;
        int escolha;
        double resi;
        double corre;
        double tens;

        System.out.print("Qual grandeza deseja medir? ");
        escolha = entrada.nextInt();



        if (escolha == 1){
            System.out.println("Digite o valor da Resistência: ");
            resi = entrada.nextDouble();

            System.out.println("Digite o valor da corrente: ");
            corre = entrada.nextDouble();

            result = resi * corre;

            System.out.println("O valor da Tensão é de: " + result + " V");


        } else if (escolha == 2){
            System.out.println("Digite o valor da Tensão: ");
            tens = entrada.nextDouble();

            System.out.println("Digite o valor da corrente: ");
            corre = entrada.nextDouble();

            result = tens / corre;

            System.out.println("O valor da Resistência é de: " + result + " Ohm");


        } else if (escolha == 3){
            System.out.println("Digite o valor da Tensão: ");
            tens = entrada.nextDouble();

            System.out.println("Digite o valor da Resistência: ");
            resi = entrada.nextDouble();

            result = tens / resi;

            System.out.println("O valor da Corrente é de: " + result + " A");


        } else if (escolha == 4){

            System.out.println("Você saiu do programa.");

        } else {
            System.out.println("Opção inválida.");
        }

    }
}
		
		
		
		