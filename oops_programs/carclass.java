package oops_programs;
//Class & obj creation with simple example || basic template
class carclass {

    String brand;
    int speed;

    void drive() {
        System.out.println(brand + " is driving at " + speed + "k");
    }

    public static void main(String[] args) {
        carclass obj = new carclass();
        obj.brand = "Mustang";
        obj.speed = 200;
        obj.drive();
    }
}
