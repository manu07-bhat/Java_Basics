package Numbers_Programs;

import java.util.Scanner;

public class Digitcount {
    public static void main(String agrs[]) {
        Scanner scan = new Scanner(System.in);
        System.err.print("Ener the number");
        int number = scan.nextInt();
        int count = 0;
        if (number < 0) {
            number = number * -1;
        } else if (number == 0) {
            number = 1;
        }

        while (number > 0) {
            number = number / 10;
            count++;
        }
        scan.close();
        System.err.print("Digit count = " + count);
    }

}
