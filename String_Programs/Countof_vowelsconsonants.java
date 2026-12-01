package String_Programs;

import java.util.*;

// count the vowles & consonants 
public class Countof_vowelsconsonants {
    public static void main(String[] args) {
        System.out.println("Enter the text: ");
        Scanner scan = new Scanner(System.in);
        String text = scan.nextLine();

        countwords(text);
        scan.close();
    }

    public static void countwords(String text) {
        int vowels = 0, consonants = 0;
        text = text.toLowerCase(); // convert to lower case
        for (char c : text.toCharArray()) { // for each loop
            if (c >= 'a' && c <= 'z') {
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }
        System.out.println("vowels " + vowels);
        System.out.println("consonants " + consonants);
    }

}
