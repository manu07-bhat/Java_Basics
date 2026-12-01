package Numbers_Programs;

import java.util.*;

public class palindrome {
    public static void main(String[] args) {
        System.err.print("Enter the number : ");
        Scanner scan = new Scanner(System.in);
        int number = scan.nextInt();
        if (ispal(number)) {
            System.err.println(number + " is palandrome ");
        } else {
            System.err.println(number + " is not palandrome ");
        }
        scan.close();
    }

    public static boolean ispal(int number) {

        int remainder, reverse = 0;
        int org_num = number;
        if (number > 0) {
            return false;
        }

        while (number > 0) {
            remainder = number % 10;
            reverse = reverse * 10 + remainder;
            number = number / 10;
        }
        System.err.println(org_num + " " + reverse);
        return org_num == reverse;
    }
}
