package Methods;

import java.util.Scanner;

public class EvenOdd {

    static boolean EvenOdd (int n){
        return n % 2 == 0;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        if (EvenOdd(n)){
            System.out.println("Even");
        }
        else{
            System.out.println("Odd");
        }
    }
}
