package String_Programs;

import java.util.*;

//permutations all kinds of combination ex ab = ab, ba 2 combination 
public class permutations {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String text = scan.nextLine();

        permute(text, "");
        scan.close();
    }

    public static void permute(String str, String prefix) {
        if (str.length() == 0) {
            System.out.println(prefix);
        } else {
            for (int i = 0; i < str.length(); i++) { //input abc
                String rem = str.substring(0, i) + str.substring(i + 1); //rem a, bc
                permute(rem, prefix + str.charAt(i)); //rem =a, prefix =''+ a
            }
        }
    }

}
