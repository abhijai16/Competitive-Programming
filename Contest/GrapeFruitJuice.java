import java.util.*;

public class GrapeFruitJuice{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while(t-- > 0){
            int n = sc.nextInt();
            int k = sc.nextInt();
            int p = sc.nextInt();

            int[] arr = new int[n];
            long ans = 0;

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
                ans += arr[i];
            }

            Arrays.sort(arr);

            for (int i = 0; i + k <= n; i += k) {
                long sum = 0;

                for (int j = i; j < i + k; j++) {
                    sum += arr[j];
                }

                if (sum < p) {
                    ans = ans - sum + p;
                } else {
                    break;
                }
            }

            System.out.println(ans);
        }
    }
}