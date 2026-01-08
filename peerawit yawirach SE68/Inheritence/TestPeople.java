package Inheritence;

public class TestPeople {
    public static void main(String[] args) {
        Person peter = new Person("Peter");
        Student susan = new Student("Susan");
        Employee eva = new Employee("Eva");
        Faculty frank = new Faculty("Frank");
        Staff shane = new Staff("Shane");

        peter.CallName("Peter");
        susan.CallName("Susan");
        eva.CallName("Eva");
        frank.CallName("Frank");
        shane.CallName("Shane");
    }
}
