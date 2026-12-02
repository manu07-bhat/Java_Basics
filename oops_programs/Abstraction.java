/*
 Abstraction - Showing essential features without knowing the background deatils.
    Benefits of Abstraction:
    Reduces complexity.
    Enhances maintainability.

    Ex: tablets

    Point to remember:
    An abstract method has no implementation (no method body).
    We cannot create an object directly from an abstract class.
*/

package oops_programs;

abstract class Shape {
    abstract void draw();
}

class Circle extends Shape {
    void draw() {
        System.out.println("Drawing a Circle");
    }
}

class Rectangle extends Shape {
    void draw() {
        System.out.println("Drawing a Rectangle");
    }
}

public class Abstraction {
    public static void main(String[] args) {
        Shape obj1 = new Circle(); // Circle object & referenc to Shape class
        Shape obj2 = new Rectangle();
        obj1.draw();
        obj2.draw();
    }
}

/*
 * 
 * 
 * Concept : Meaning
 * 
 * Abstraction - Hiding implementation details
 * Abstract class - A class that cannot be instantiated directly || means we cannot create an object of an abstract class using the new keyword.
 * Abstract method - A method without a body
 * Inheritance - Child classes inherit property from a parent class
 * Method overriding - Child classes provide their own method implementation
 * Runtime polymorphism - Method execution depends on the actual object
 * 
 */