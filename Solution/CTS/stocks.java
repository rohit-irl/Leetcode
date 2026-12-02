import java.util.*;
class stocks{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        int buy = arr[0];
        int sell = 0;
        int profit = 0;
        for(int i  = 1; i < n; i++){
            profit = Math.max(profit, arr[i] - buy);
            buy = Math.min(buy, arr[i]);
        }
        System.out.println(profit);
    }
} 