package String_Programs;

import java.util.*;

public class Count_words {

    public static void main(String[] args) {
        System.err.println("enter the text :");
        Scanner scan = new Scanner(System.in);
        String text = scan.nextLine();
        // String text2 = text.trim(); // will trim out extra space infront & at the end
        int count = 1;

        for (int i = 0; i < text.length() - 1; i++) {
            if ((text.charAt(i) == ' ') && (text.charAt(i + 1) != ' ')) {
                count++;
            }
        }
        System.out.println(count);
        scan.close();
    }
}
