import java.util.Scanner;

public class ex08_dec_combustiveis {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("      Descontos de Combustivél");
        System.out.println("==========================================");

        System.out.println("Comb. e quantidade	Desconto (%)");
        System.out.println("Álcool até 20L            3%");
        System.out.println("Álcool acíma de 20L       5%");
        System.out.println("Gasolina até 20L          4%");
        System.out.println("Gasolina acíma de 20L     6%");

        System.out.println("==========================================");

        String tipo;
        double desc;
        double valor;
        double quant;
        double valorfinal;

        System.out.println("A (Alcool)  ou  G (Gasolina)? ");
        tipo = entrada.nextLine();

        if (tipo.equals("A") || tipo.equals("a") || tipo.equals("G") || tipo.equals("g")) {

            System.out.println("Quantos litros deseja? ");
            quant = entrada.nextDouble();


            if (tipo.equals("A") || tipo.equals("a")){
                valor = 2.89;

                if (quant <= 20){
                    desc = 3;
                    valorfinal = (valor * quant) - (valor * quant * desc / 100);

                } else{
                    desc = 5;
                    valorfinal = (valor * quant) - (valor * quant * desc / 100);

                }

                System.out.printf("O total a pagar é de: %.2f R$.\n",valorfinal);

            }else if (tipo.equals("G") || tipo.equals("g")){
                valor = 4.95;

                if (quant <= 20){
                    desc = 4;
                    valorfinal = (valor * quant) - (valor * quant * desc / 100);

                } else{
                    desc = 6;
                    valorfinal = (valor * quant) - (valor * quant * desc / 100);

                    System.out.printf("O total a pagar é de: %.2f R$.\n",valorfinal);
                }
            }

        }else {
            System.out.printf("Conteudo Inválido");
        }

    }
}













