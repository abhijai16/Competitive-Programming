
import java.util.Scanner;

public class LettersDown {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            char[] s = sc.next().toCharArray();

            int count = 0;
            for (char c = 'z'; c > 'a'; c--) {

                boolean needOperation = false;

                for (int i = 0; i < n / 2; i++) {

                    char left = s[i];
                    char right = s[n - 1 - i];

                    if ((left == c && right < c) ||
                        (right == c && left < c)) {

                        needOperation = true;
                        break;
                    }
                }

                if (needOperation) {

                    for (int i = 0; i < n; i++) {
                        if (s[i] == c) {
                            s[i]--;
                        }
                    }

                    count++;
                }
            }

            System.out.println(count);
        }

        sc.close();
    }
}
