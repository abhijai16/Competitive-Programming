
import java.util.Scanner;

public class Avalanche {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            int k = sc.nextInt();

            int parity = 0;

            for (int i = 0; i < n; i++) {

                long stones = sc.nextLong();
                if (i % (k + 1) == 0) {
                    parity ^= (int)(stones % 2);
                }
            }

            if (parity == 1) {
                System.out.println("Alice");
            } else {
                System.out.println("Bob");
            }
        }

        sc.close();
    }
}
