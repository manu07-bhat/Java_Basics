package Interface;

interface printable {
    void print();// Abstract method
}

class Document implements printable {
    public void print() {
        System.out.println("Printing the docment..");
    }
}

public class Program1 {
    public static void main(String[] args) {
        printable obj = new Document();
        obj.print();

    }
}
/*
 * An interface defines a set of rules (contracts) that a class must follow.
 * interface → Keyword used to create an interface.
 * Printable → Name of the interface.
 * void print(); → A method without a body.
 * 
 * Printable → Reference type (interface).
 * doc → Reference variable.
 * new Document() → Actual object being created.
 * 
 */