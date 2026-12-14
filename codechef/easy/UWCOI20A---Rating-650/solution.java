
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            long max = 0;

            for (int i = 0; i < n; i++) {

                long height = sc.nextLong();

                if (height > max) {
                    max = height;
                }
            }

            System.out.println(max);
        }

        sc.close();
    }
}
