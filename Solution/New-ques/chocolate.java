import java.util.Arrays;

public class chocolate {
    public static void main(String[] args) {

        int[] arr = {4, 5, 0, 1, 9, 0, 5, 0};
        int[] ans = new int[arr.length];
        int j = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                ans[j] = arr[i];
                j++;
            }
        }
        System.out.println(Arrays.toString(ans));
    }
}