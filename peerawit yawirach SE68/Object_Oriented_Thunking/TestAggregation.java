package Object_Oriented_Thunking;

public class TestAggregation {
    public static void main(String[] args) {
        Address home = new Address("123 Main st", "Chiang Mai", "50000");
        Student bob = new Student("682115032", "Bob", home);
        System.out.println(bob.getStudentInfo());
    }
}
