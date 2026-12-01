
/*
Inheritance Super keyword
The super keyword is used to refer to the immediate parent class object.
super helps a child class access the variables, methods, and constructors of its parent class.

1# super – To access parent class variables.
2# super() – To call parent class constructor.
3# super.method() – To call parent class methods.
============================================================================
*/

package oops_programs;

class Father {

    String name = "Ramesh";

    void display() {
        System.out.println("access used super keyword");
    }
}

class Son extends Father {

    String name = "Rahul";

    void display() {

        System.out.println("Son name: " + name);

        System.out.println("Father name: " + super.name);
        super.display();
    }
}

public class Inheritance_2 {

    public static void main(String[] args) {

        Son obj = new Son();

        obj.display();

    }
}
