package Numbers_Programs;

import java.util.*;

public class SumDight {
    public static void main(String[] args) {
        System.err.print("Enter the number: ");
        Scanner scan = new Scanner(System.in);
        int number = scan.nextInt();
        int lastdight, sum = 0;

        while (number > 0) {
            lastdight = number % 10;
            sum = sum + lastdight;
            number = number / 10;
        }
        System.err.println("Sum :" + sum);
        scan.close();
    }
}
