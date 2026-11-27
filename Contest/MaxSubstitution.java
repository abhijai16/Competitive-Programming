import java.io.*;
import java.util.*;

public class MaxSubstitution {
    static final long MOD = 1_000_000_007L;

    static long power(long b, long e) {
        b %= MOD;
        
        if(b < 0){
            b += MOD;
        }
        long r = 1;

        while(e > 0){
            if ((e & 1) == 1) r = r * b % MOD;
            b = b * b % MOD;
            e >>= 1;
        }

        return r;
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());

        StringBuilder sb = new StringBuilder();

        while (t-- > 0){
            int n = Integer.parseInt(br.readLine().trim());

            StringTokenizer st = new StringTokenizer(br.readLine());

            long[] a = new long[n];

            for(int i = 0; i < n; i++){
                a[i] = Long.parseLong(st.nextToken());
            }
            Arrays.sort(a);

            long d = 0;
            for(int i = 1; i < n; i++){
                if(a[i] == a[i - 1]){
                    d = a[i];
                }
            }
            long lo = Math.max(d, 1);

            long ans = 0, prev = 0;
            int i = 0;

            while(i < n){
                int s = i;
                long v = a[i];
                while (i < n && a[i] == v) i++;
                int e = i;

                long L = Math.max(prev + 1, lo), R = v - 1;

                if(L <= R){
                    long k = n - s;
                    ans += power(R, k) - power(L - 1, k);
                    ans %= MOD;
                }
                if(v >= lo){
                    ans += power(v, n - e);
                    ans %= MOD;
                }

                prev = v;
            }

            ans = ((ans % MOD) + MOD) % MOD;
            sb.append(ans).append("\n");
        }

        System.out.print(sb);
    }
}
