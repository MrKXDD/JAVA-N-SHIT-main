package Inheritence;

public class Person {
    String pname,paddress,pphone,pemail;
    public Person(String name){
        pname = name;
    }

    public void CallName(String name){
        System.out.println("Person: " + name);
    }
}
