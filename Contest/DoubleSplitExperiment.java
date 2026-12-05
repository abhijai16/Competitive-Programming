import java.util.*;

public class DoubleSplitExperiment{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            long[] prefix = new long[n + 1];

            for (int i = 1; i <= n; i++) {
                prefix[i] = prefix[i - 1] + sc.nextInt();
            }

            long total = prefix[n];
            long target = total + 1;
            long ans = 0;

            HashMap<Long, Integer> map = new HashMap<>();

            for (int j = 2; j < n; j++) {
                long left = prefix[j - 1] + 1;

                map.put(left, map.getOrDefault(left, 0) + 1);

                long right = total - prefix[j] + 1;

                if (right == 0) {
                    if (target == 0) {
                        ans += j - 1;
                    }
                } else if (target % right == 0) {
                    long required = target / right;

                    ans += map.getOrDefault(required, 0);
                }
            }

            System.out.println(ans);
        }
    }
}