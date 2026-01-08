package Inheritence;

public class Staff extends Employee {
    String title;

    public Staff(String name) {
        super(name);
    }

    @Override
    public void CallName(String name){
        System.out.println("Staff: " + name);
    }
}
