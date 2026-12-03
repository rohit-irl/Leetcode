import java.util.*;
class coin{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String s = sc.next();
        int arr[] = new int[n];
        int sum = 0;
        for(int i = 0; i < n; i++){
            arr[i] = s.charAt(i) - '0';
            sum = sum + arr[i];
        }
        Arrays.sort(arr);
        int total = 0;
        for(int i = n - 1; i >= 0; i--){
            total = total + sum;
            sum = sum - arr[i];
        }
        System.out.println(total);
    }
}
