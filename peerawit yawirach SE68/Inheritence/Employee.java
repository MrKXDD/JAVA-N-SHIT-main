package Inheritence;

public class Employee extends Person {
    String office;
    double salary;

    public Employee(String name) {
        super(name);
    }

    @Override
    public void CallName(String name){
        System.out.println("Employee: " + name);
    }
    }
