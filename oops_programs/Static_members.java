/*
The static keyword denotes that a field or method belongs to the class, not any specific instance. These are shared across all instances of the class.

*/

package oops_programs;

class Counter {
    static int count = 0;

    Counter() {
        count++;
    }

    static void display() {
        System.out.println("Count: " + count); // Static method accessing static field
    }

}

public class Static_members {
    public static void main(String[] args) {
        new Counter(); // +1
        new Counter(); // +1 so total is 2
        Counter.display();
    }
}
