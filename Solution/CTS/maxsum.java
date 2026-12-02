import java.util.*;
class maxsum{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        if(n == 1){
            System.out.println(arr[0]);
            return;
        }
        int prev2 = 0;
        int prev1 = arr[0];
        for(int i  = 1; i < n; i++){
            int take = arr[i] + prev2;
            int skip  = prev1;
            int curr = Math.max(take, skip);
            prev2 = prev1;
            prev1 = curr;
        }
        System.out.println(prev1);
    }
}