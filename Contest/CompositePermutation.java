import java.util.*;

public class CompositePermutation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();

        while (t-- > 0){
            int n = sc.nextInt();
            if(n < 4){
                sb.append(-1).append("\n");
                continue;
            }
            int[] p = new int[n + 1];

            for(int i = 1; i <= n; i++){
                p[i] = i;
            }
            p[1] = 4;
            p[4] = 1;

            for(int i = 1; i <= n; i++){
                sb.append(p[i]).append(" ");
            }
            sb.append("\n");
        }
        
        System.out.print(sb);
    }
}
