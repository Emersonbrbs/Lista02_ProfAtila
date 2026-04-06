
import java.util.Scanner;

public class ex11_um_a_cem {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("         Contagem de 1 a 100");
        System.out.println("==========================================");

        int num = 1;

        while (num < 101) {
            System.out.println(num);
            num = num + 1;
        }

    }
}