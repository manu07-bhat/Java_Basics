package String_Programs;

import java.util.*;

public class Reverse {
    public static void main(String[] args) {
        // System.err.print("Enter the string: ");
        Scanner scan = new Scanner(System.in);
        String s1 = scan.nextLine();
        String s2 = "";
        for (int i = s1.length() - 1; i >= 0; i--) {
            s2 = s2 + s1.charAt(i);
        }
        scan.close();
        System.err.println(s2);
    }
}
