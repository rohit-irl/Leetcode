import java.util.*;
class gapsum{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.println(gap(s));
    }
    public static int gap(String s){
        int sum = 0;
        for(int i = 0; i < s.length() - 1; i++){
            int curr = s.charAt(i);
            int next = s.charAt(i + 1);
            sum = sum + (next - curr);
        }
        return sum;
    }
}