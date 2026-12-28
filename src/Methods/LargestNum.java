package Methods;
import java.util.Scanner;
public class LargestNum {
    static int LarNum(int a, int b){
        if (a>b){
            return a;
        }
        else{
            return b;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int res = LarNum(n,m);
        System.out.println("the largest number out of the two nos. is = "+res);

    }
}
