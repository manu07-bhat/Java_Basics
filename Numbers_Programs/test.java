package Numbers_Programs;

import java.util.*;

public class test {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.print("Enter any number: ");
        int num = scan.nextInt();
        if (num % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("odd");
        }
        scan.close();
    }
}
