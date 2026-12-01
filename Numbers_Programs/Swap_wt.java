package Numbers_Programs;

import java.util.*;

public class Swap_wt {

    public static void main(String args[]) {
        System.out.println("Enter the number to swap");
        Scanner scan = new Scanner(System.in);
        int n1 = scan.nextInt();
        int n2 = scan.nextInt();
        System.out.println("Before swapping : " + n1 + " " + n2);

        n1 = n1 + n2;
        n2 = n1 - n2;
        n1 = n1 - n2;
        System.out.print("After swapping : " + n1 + " " + n2);
        scan.close();
    }
}
