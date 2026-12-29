package Methods;
import java.util.Scanner;
public class Prime {
    static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        } else {
            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    return false;
                }
            }
            return true;
        }
    }
    static void main(String[] args) {
     Scanner sc = new Scanner (System.in);
        System.out.println("Enter the Number :");
        int a = sc.nextInt();
        boolean res = isPrime(a);
        if (!res){
            System.out.println("The no. "+a+ " is not prime");
        }else{
            System.out.println("The no. "+a+" is prime");
        }
    }
}
