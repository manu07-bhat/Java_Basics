package String_Programs;

import java.util.*;

public class Duplicate_Char {
    public static void main(String[] args) {
        // Duplicate_Char obj = new Duplicate_Char();
        // obj.duplicateCharacterCount("tetsts");
        duplicateCharacterCount("1417258369");
    }

    // public
    static void duplicateCharacterCount(String input) {
        HashMap<Character, Integer> charCountMap = new HashMap<>();
        char[] strArray = input.toCharArray();

        for (char c : strArray) {
            if (charCountMap.containsKey(c)) {
                charCountMap.put(c, charCountMap.get(c) + 1);
            } else {
                charCountMap.put(c, 1);
            }
        }

        Set<Character> charsInString = charCountMap.keySet();
        System.out.println("Duplicate Characters in : " + input);
        for (Character ch : charsInString) {
            if (charCountMap.get(ch) > 1)
                System.out.println(ch + " : " + charCountMap.get(ch));
        }
    }
}
