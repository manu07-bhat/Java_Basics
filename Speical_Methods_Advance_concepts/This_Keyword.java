/*
It is mainly used for three purposes:

Resolving naming conflicts: To differentiate between class attributes (instance variables) and method or constructor parameters that have the same name.
Calling another constructor: To call another constructor within the same class using this().
Referring to the current object: To access the current object's variables and methods.
*/

package Speical_Methods_Advance_concepts;

class Employee {
    String name;

    Employee(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("Employee name :" + this.name);
    }
}

class This_Keyword {
    public static void main(String[] args) {
        Employee obj = new Employee("Manoj");
        obj.display();
    }
}
