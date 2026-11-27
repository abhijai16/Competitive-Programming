import java.util.*;

public class PicnicForTwo{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int l = sc.nextInt();
            int a = sc.nextInt();
            int b = sc.nextInt();

            boolean[] strawberry = new boolean[l];
            boolean[] blueberry = new boolean[l];

            int pos = 0;

            while (!strawberry[pos]) {
                strawberry[pos] = true;
                pos = (pos + a) % l;
            }

            pos = 0;

            while (!blueberry[pos]) {
                blueberry[pos] = true;
                pos = (pos + b) % l;
            }

            int count = 0;

            for (int i = 0; i < l; i++) {
                if (strawberry[i] && blueberry[i]) {
                    count++;
                }
            }

            System.out.println(count);
        }
    }
}