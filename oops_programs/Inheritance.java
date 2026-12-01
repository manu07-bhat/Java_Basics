/*
Inheritance means one class can acquire (use) the properties and methods of another class.
In simple words: One class can reuse the code of another class.
in Java, a child class can inherit variables and methods from a parent class

1# Inheritance = Code Reusability.
2# extends is used for class inheritance.
3# Parent class is also called superclass.
4# Child class is also called subclass.
4# Java does not support multiple inheritance through classes.
===================================================================================================
*/

package oops_programs;

//parent class
class Father {
    String name = "FATHER";

    void property() {
        System.err.println("Father's property");
    }

}

class Child extends Father {
    void bike() {
        System.out.println("Son has a bike");
    }
}

public class Inheritance {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.bike();
        obj.property();
        System.out.println(obj.name);
    }
}
