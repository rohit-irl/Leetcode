public class Frequency {
    public static void main(String args[]) {
        int arr[] = {10, 20, 10, 30, 20, 10, 40, 30, 20, 10, 40, 40, 40, 40};
        int n = arr.length;
        for(int i = 0; i < n; i++) {
            int count = 1;
            if(arr[i] == -1) {
                continue;
            }
            for(int j = i + 1; j < n; j++) {
                if(arr[i] == arr[j]) {
                    count++;
                    arr[j] = -1;
                }
            }
            System.out.println(arr[i] + " - " + count);
        }
    }
}