package Numbers_Programs;

import java.util.*;

public class Primenumber {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int number = scan.nextInt();

        if (isprime(number)) {
            System.out.println("Prime number");
        } else {
            System.out.println("Not a prime number");
        }
        scan.close();

    }

    public static boolean isprime(int num) {
        if (num < 2) {
            return false;
        }
        for (int i = 2; i < num/2; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}
