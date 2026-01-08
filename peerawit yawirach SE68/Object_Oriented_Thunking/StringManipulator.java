package Object_Oriented_Thunking;

public class StringManipulator {

    public static void main(String[] args) {
        String s1 = "Hello";
        String s2 = "Hello";
        String s3 = new String("Hello");
        StringBuilder SB = new StringBuilder("programming");
        SB.insert(0,"fun");
        SB.append(" is great");
        SB.delete(0,3);

        System.out.println(s1 == s2);
        System.out.println(s1 == s3);
        System.out.println(s1.equals(s3));
        System.out.println(SB);

    }
}
