/*

POLY = Many | MORPH = Forms | Polymorphism means having many forms
Polymorphism allows objects to take multiple forms, enabling the same method to behave differently based on context. It is achieved through:

Compile-time Polymorphism (Method Overloading)
Runtime Polymorphism (Method Overriding)

Ex:
Imagine a person:

At home, he behaves like a son.
At school, he behaves like a student.
At work, he behaves like an employee.

*/

package oops_programs;

class Calculator {

    /*
     * Important: Both methods have the same name, but different parameter types.
     * That's called Method Overloading. Compile-time Polymorphism
     * Method overloading can happen by changing:
     * Number of parameters.[int a, int b, int c]
     * Type of parameters. [int a , float b]
     * Order of parameter types. [int a , float b, int c]
     * 
     * Overloading = What method should Java call? It decides based on the arguments
     * at compile time.
     */

    // add 2 integer
    int add(int a, int b) { // int add (int a , int b) { return int value }
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }
}

class Animal {
    /*
     * Overriding = Whose method should Java call? It decides based on the actual
     * object at runtime.
     * Method Overriding (Runtime Polymorphism)
     * Same method signature & parameters
     * Requires inheritance
     * 
     * 
     */
    void sound() {
        System.out.println("Some generic animal sound");
    }
}

class Cat extends Animal {
    @Override

    void sound() {

        System.out.println("Meow");
    }
}

class Dog extends Cat {
    @Override
    void sound() {
        super.sound();
        System.out.println("Bark");
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        Calculator obj = new Calculator();
        System.out.println("DOUBLE " + obj.add(1.3, 02.7));
        System.out.println("INTEGER " + obj.add(1, 02));
        System.out.println("----------------------------");
        Animal obj2 = new Cat();
        obj2.sound();
        Cat obj3 = new Dog();
        obj3.sound();
    }

}
