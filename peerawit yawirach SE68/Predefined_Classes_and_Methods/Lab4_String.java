package Predefined_Classes_and_Methods;

public class Lab4_String {
    public static void main(String[] args) {
        String data = " LogID: 582103 ";

        String Trim = data.trim();
        System.out.println("After Trim: " + Trim.substring(Trim.indexOf(":") + 1));

        int colonindex = Trim.indexOf(":");

        String extract = Trim;

        String uppercaser = extract.toUpperCase();
        System.out.println("After convert: " + uppercaser);

        int length = uppercaser.length();
        System.out.println("Length of string: " + length);

        System.out.printf("| ID: %s | Length: %d |%n", uppercaser, length);
    }
}
