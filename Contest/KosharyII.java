import java.util.*;

public class KosharyII{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            long x = sc.nextLong();
            long k = sc.nextLong();

            long min = k + k / 2;
            long max = 3 * k - k / 2;

            if (x >= min && x <= max) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}