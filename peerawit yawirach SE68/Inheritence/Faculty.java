package Inheritence;

public class Faculty extends Employee {
    String officeHrs, rank;

    public Faculty(String name) {
        super(name);
    }

    @Override
    public void CallName(String name){
        System.out.println("Faculty: " + name);
    }
}
