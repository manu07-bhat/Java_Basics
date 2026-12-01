/* 
Encapsulation in Java simply means wrapping data (variables) and methods into a single unit (class) and protecting the data from direct access.
Encapsulation = Data Hiding + Data Binding.
Encapsulation protects data by restricting direct access to variables and allowing access through methods.

Simple real-life example
Think of an ATM machine:
You can withdraw money.
You can check your balance.
But you cannot directly access or change the bank's internal data.

Important points to remember
1# private variables protect data.
2# setName() and setAge() are setter methods.
3# getName() and getAge() are getter methods.
4# this refers to the current object.


getters and setters.
==================================================================================================================
*/

package oops_programs;

class Person {
    // private attributes
    private String name;
    private int age;

    // getter for name
    public String getName() {
        return name;
    }

    // Getter for age
    public int getAge() {
        return age;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Setter for age
    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Age must be positive.");
        }
    }

}

public class Encapsulation {
    public static void main(String[] args) {
        // Creating object
        Person p = new Person();
        // Setting values using setters
        p.setName("John");
        p.setAge(10);

        // Getting values using getters
        System.out.println(p.getName() + " is " + p.getAge() + " years old.");
    }
}
