package Methods;
import java.util.Scanner;

public class Sum {
    static int sum(int a, int b){
        return a+b;
    }
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int res = sum(n,m);
        System.out.println("The sum of two nos. is = "+res);
    }
}
