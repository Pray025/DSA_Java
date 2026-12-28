package Methods;
import java.util.Scanner;

public class SquareNum {
    static int sq(int a){
        return a*a;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int res = sq(n);
        System.out.println("Square of the number " +n+ " is ="+ res);
    }

}
