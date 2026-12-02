/*
Easy trick to remember:
Private = Only my class.
Default = My package.
Protected = My package + child classes.
Public = Everyone.
*/

package Speical_Methods_Advance_concepts;

class Example {

    private int privateValue = 10; // Private: restricted to this class
    public int publicValue = 20; // public value

    public int getPrivateValue() {
        return privateValue; // Controlled access via a public method
    }

    protected void eat() {
        System.out.println("Animal is eating");
    }

}

class Ani extends Example {
    void dispaly() {
        eat();
    }
}

public class Access_sper {
    public static void main(String[] args) {
        Example obj = new Example();
        System.out.println(obj.getPrivateValue()); // private
        System.out.println(obj.publicValue); // public
        Ani obj2 = new Ani(); //protected
        obj2.eat();
    }
}
