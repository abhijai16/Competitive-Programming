import java.io.*;
import java.util.*;


public class DiverseString {

    static long f(long m, long n) {
        long z = n - m;
        return 1 + m * (m + 1) / 2 + z * (z + 1) / 2;
    }
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine().trim());

        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            int n = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());

            String s = br.readLine().trim();

            int m0 = 0;
            for (int i = 0; i < n; i++){
                if(s.charAt(i) == '1'){
                    m0++;
                }
            }

            long lo = Math.max(0, m0 - k);
            long hi = Math.min(n, m0 + k);

            sb.append(Math.max(f(lo, n), f(hi, n))).append("\n");
        }
        System.out.print(sb);
    }
}
