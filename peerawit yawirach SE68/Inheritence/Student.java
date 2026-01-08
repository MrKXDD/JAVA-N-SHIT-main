package Inheritence;

public class Student extends Person {
    public static final int freshman = 1, sophomore = 2, junior = 3, senior = 4;

    public Student(String name) {
        super(name);
    }

    @Override
    public void CallName(String name){
        System.out.println("Student: " + name);
    }
}
