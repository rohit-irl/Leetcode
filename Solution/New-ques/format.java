import java.util.*;
class format{
public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int res = -1;
    int max = Integer.MIN_VALUE;
    for(int i = 1; i <= n; i++){
        String str = sc.next();
        if(str.startsWith("File_")){
            int num = Integer.parseInt(str.substring(5));
            res = Math.max(res, num);
        }
    }
    System.out.println(res);
}
}