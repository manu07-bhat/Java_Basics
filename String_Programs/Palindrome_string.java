package String_Programs;

import java.util.*;

public class Palindrome_string {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String text = scan.nextLine();
        String reverse = "";

        for (int i = text.length() - 1; i >= 0; i--) {
            reverse = reverse + text.charAt(i);
        }
        System.out.println(text);
        System.out.println(reverse);
        if (text.equals(reverse)) {
            System.out.println("Palandrome");
        } else {
            System.out.println("Not a palandrome");
        }
        scan.close();
    }
}
