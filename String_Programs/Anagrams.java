package String_Programs;

import java.util.*;

/*Anagram  means - same charactors, same length but different positions
    Listen == silent /Anagram
    hello == world /not an Anagram
*/
public class Anagrams {
    public static void main(String[] args) {
        System.out.print("Enter the 2 seperate text : ");

        Scanner scan = new Scanner(System.in);
        String str1 = scan.nextLine();
        String str2 = scan.nextLine();

        System.out.println(Anag(str1, str2));

        if (Anag(str1, str2)) {
            System.out.println("words are Anagram");
        } else {
            System.out.println("not a anagram");
        }

        scan.close();
    }

    public static boolean Anag(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }

        int[] charCount = new int[256]; // character count array
        for (int i = 0; i < s1.length(); i++) {
            charCount[s1.charAt(i)]++;
            charCount[s2.charAt(i)]--;
        }
        for (int count : charCount) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }
}
