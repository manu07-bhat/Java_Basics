package oops_programs;

class enp {

    private int val;
    private String name;

    // getter
    public int getName() {
        return val;
    }

    public String getString() {
        return name;
    }

    // setters
    public void setVal(int val) {
        this.val = val;
    }

    public void setName(String n1) {
        this.name = n1;
    }
}

public class sample {
    public static void main(String[] args) {
        enp obj = new enp();
        obj.setVal(10);
        obj.setName("jack");

        System.out.println(obj.getName() + " value " + obj.getString());

    }
}
