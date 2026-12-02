import java.util.*;
class equilibrium{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        int total = 0;
        boolean found = false;
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
            total = total + arr[i];
        }
        int left = 0;
        int right = 0;
        for(int i = 0; i < n; i++){
            right = total - left - arr[i];
            if(left == right){
                found = true;
                System.out.println(i);
                break;
            }
            left = left + arr[i];
        }
        if(!found){
            System.out.println(-1);
        }
    }
}