import java.util.*;

public class tatar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            String s = sc.next();
            boolean ok = true;
            for (int i = 0; i < k; i++) {
                int ones = 0;
                for (int j = i; j < n; j += k) {
                    if (s.charAt(j) == '1') {
                        ones++;
                    }
                }
                if (ones % 2 != 0) {
                    ok = false;
                }
            }
            System.out.println(ok ? "YES" : "NO");
        }
        sc.close();
    }
}