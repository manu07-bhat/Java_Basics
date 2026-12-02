/*
Constructors: Special Methods to Initialize Objects
A constructor is a special method invoked when an object is created.
    Features of Constructors:
    The name of the constructor is the same as the class name.
    It does not have a return type.
    Constructors can be overloaded.
*/

package Speical_Methods_Advance_concepts;

class Car {
    int speed;
    String brand;

    // Constructor
    Car(String brand, int speed) { //constructor name is exactly the same as the class name: Car. | It does not have a return type, not even void.
        this.brand = brand;
        this.speed = speed;
    }

    void display() {
        System.out.println("Brand: " + brand + ", Speed: " + speed);
    }
}

public class Constructor {
    public static void main(String[] args) {
        Car obj = new Car("TATA", 200);
        obj.display();
    }
}
