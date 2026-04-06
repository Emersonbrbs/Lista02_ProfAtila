import java.util.Scanner;
public class ex13_somente_pares {
    public static void main(String[] args) {

        int num = 1;

        while (num <= 100) {
            if (num % 2 == 0) {
                System.out.println(num);
            }
            num++;
        }
    }
}
