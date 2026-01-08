package Object_Und_Class;

public class CounterTest {
    public static void main(String[] args) {
        Counter c1 = new Counter(0);
        Counter c2 = new Counter(0);

        c1.click();
        c1.click();
        System.out.println("c1 current count:" + c1.count);
        c1.reset();
        System.out.println("c1 count after reset:" + c1.count);

        c2.click();
        c2.click();
        c2.click();
        System.out.println("c2 current count:" + c2.count);
        c2.reset();
        System.out.println("c2 count after reset:" + c2.count);

    }
}
