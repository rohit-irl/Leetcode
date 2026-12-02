import java.util.*;
class maxscore{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        int score = 0;
        for(int i = n - 1; i >= 0; i--){
            int digit = arr[i];
            int rem = i;
            score = score + digit * rem;
        }
        System.out.println(score);
        sc.close();
    }
}