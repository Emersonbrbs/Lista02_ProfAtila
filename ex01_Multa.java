import java.util.Scanner;

public class ex01_Multa {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Qual a velocidade do seu veículo? (km/h) ");
        double velo = entrada.nextDouble();

        double limite = 80;
        double multiplicador;
        double multa;

        if (velo > limite) {
            multiplicador = velo - limite;
            multa = 50 * multiplicador;

            System.out.println("Você foi multado no valor de " + multa + " R$ por ultrapassar " + (velo - limite)  + "km/h dos 80km/h permitidos.");
        } else {
            System.out.println("Sem multa dessa vez.");
        }

        System.out.print("Lembrando que a acima do limite equivale a R$50 por KM/h.");


    }

}