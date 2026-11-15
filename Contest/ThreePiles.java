
import java.util.Scanner;

public class ThreePiles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int testCase = sc.nextInt();

        for(int i=0; i<testCase; i++){
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();

            if(b-a!=1 || c-b!=1){
                System.out.println("NO");
                continue;
            }
            System.out.println("YES");
        }

        sc.close();
    }
}
