package String_Programs;

import java.util.*;

public class Reverse_sen {
    public static void main(String[] args) {
        System.out.println("Enter the text");
        Scanner scan = new Scanner(System.in);
        String text = scan.nextLine();

        String[] words = text.split(" "); // String array + split

        for (int i = 0; i < words.length; i++) {
            String word2 = words[i];
            String nstr = ""; // to store the reverse string
            char ch;
            // System.out.print(word+" ");

            for (int j = 0; j < word2.length(); j++) {
                ch = word2.charAt(j);
                nstr = ch + nstr;

            }
            System.out.print(nstr + " ");
        }

        scan.close();

        
    }

}