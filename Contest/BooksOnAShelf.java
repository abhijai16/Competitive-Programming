import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class BooksOnAShelf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while(t-- > 0){

            int n = sc.nextInt();

            long[] arr = new long[n];

            for(int i = 0; i < n; i++){
                arr[i] = sc.nextLong();
            }

            Arrays.sort(arr);

            ArrayList<Long> left = new ArrayList<>();
            ArrayList<Long> middle = new ArrayList<>();
            ArrayList<Long> right = new ArrayList<>();

            int count = 0;

            for(int i = 0; i < n; ){

                int j = i;
                while(j < n && arr[j] == arr[i]){
                    j++;
                }

                int freq = j - i;

                left.add(arr[i]);

                if(freq >= 2){
                    right.add(arr[i]);
                }
                for(int k = 2; k < freq; k++){
                    middle.add(arr[i]);
                }

                count += Math.min(freq, 2);

                i = j;
            }

            Collections.reverse(right);
            System.out.println(count);

            StringBuilder sb = new StringBuilder();

            for(long x : left){
                sb.append(x).append(" ");
            }

            for(long x : middle){
                sb.append(x).append(" ");
            }

            for(long x : right){
                sb.append(x).append(" ");
            }

            System.out.println(sb.toString().trim());
        }

        sc.close();
    }
}
