package String_Programs;

import java.util.HashMap;

public class Hashmapd {
    public static void main(String[] args) {
        HashMap<Integer, String> obj = new HashMap<Integer, String>();
        obj.put(1, "Jack");
        obj.put(2, "ganga");
        obj.put(3, "king");

        System.err.println(obj);

        // System.out.println(obj.get(2)); // key

        obj.remove(3);
        // System.out.println(obj);
        obj.put(2, "ganga_1");

        // System.err.println(obj);
        System.out.println(obj);

    }
}
