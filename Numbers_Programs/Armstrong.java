package Numbers_Programs;

import java.util.*;

public class Armstrong {
    public static void main(String agrs[]) {
        System.out.println("Enter the number");
        Scanner scan = new Scanner(System.in);
        int number = scan.nextInt();
        int Orginal_copy = number;
        int lastdight, sum = 0;

        while (number > 0) {
            lastdight = number % 10;
            number = number / 10;
            sum = sum + lastdight * lastdight * lastdight;

        }
        if (Orginal_copy == sum) {
            System.err.println("Armstrong number");
        } else {
            System.err.println("Not Armstrong number");
        }

        scan.close();
    }

}
