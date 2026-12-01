package Numbers_Programs;

import java.util.*;

public class Reverse {
    public static void main(String args[]) {
        System.out.print("Enter the number : ");
        Scanner scan = new Scanner(System.in);
        int number = scan.nextInt();
        
        int reverse = 0;
        int remainder;

        while (number > 0) {

            remainder = number % 10;

            reverse = reverse * 10 + remainder;

            number = number / 10;
        }

        System.out.println("Reverse Number: " + reverse);
        scan.close();
    }

}
