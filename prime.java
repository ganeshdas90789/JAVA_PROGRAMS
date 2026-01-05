import java.util.Scanner;

public class prime {

    public static void main(String[] args) {
        // System.out.println("Enter the number");
        // Scanner sc = new Scanner(System.in);
        // int a = sc.nextInt();

        for (int j = 1; j <= 100; j++) {
            int fact = 0;
            for (int i = 1; i <= j; i++) {
                if (j % i == 0) {
                    fact++;
                }

            }
            if (fact == 2) {
                System.out.println(j);
            }
        }

    }

}
