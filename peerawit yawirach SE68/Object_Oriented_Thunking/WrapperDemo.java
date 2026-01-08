package Object_Oriented_Thunking;

public class WrapperDemo {
    public static void main(String[] args) {

        System.out.println("Max Int: " + Integer.MAX_VALUE);
        System.out.println("Min Double: " + Double.MIN_VALUE);

        Integer integerObject = Integer.valueOf("500");
        Double doubleObject = Double.valueOf("123.45");

        System.out.println("Integer object: " + integerObject);
        System.out.println("Double object: " + doubleObject);

        int convertedInt = doubleObject.intValue();
        System.out.println("Converted int value from Double: " + convertedInt);

        int parsedInt = Integer.parseInt("1999");
        System.out.println("Parsed int value: " + parsedInt);
    }
}
