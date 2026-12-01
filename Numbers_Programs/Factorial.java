package Numbers_Programs;

import java.util.*;

public class Factorial {

    public static void main(String args[]) {
        System.out.print("Enter the number : ");
        Scanner scan = new Scanner(System.in);
        int number = scan.nextInt();
        int fact = 1;

        for (int i = 1; i <= number; i++) {
            fact = fact * i;
        }
        System.out.println("Factorial of :" + number + " is " + fact);
        scan.close();
    }
}
