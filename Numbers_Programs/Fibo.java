package Numbers_Programs;

import java.util.*;

public class Fibo {
    public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        int n1 = 0, n2 = 1, next;
        System.err.println("Fibonacci Series is ");

        for (int i = 0; i <= num; i++) {
            System.out.print(n1 + " ");
            next = n2 + n1;
            n1 = n2;
            n2 = next;
        }
        scan.close();

    }
}
