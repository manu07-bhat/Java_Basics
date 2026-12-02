/* constructor overloading */

package Speical_Methods_Advance_concepts;

class Car {
    String brand;
    int speed;

    Car() {
        brand = "Unknown";
        speed = 0;
    }

    Car(String b, int s) {
        brand = b;
        speed = s;
    }

    void display() {
        System.out.println("brand " + brand + " " + "speed " + speed);
    }

    void display(String b, int s) {
        System.out.println("brand " + b + " " + "speed " + s);
    }
}

public class Con_Overloading {
    public static void main(String[] args) {
        Car car1 = new Car();
        Car obj = new Car("BMW", 300);
        car1.display();
        obj.display("ata", 300);
    }

}
