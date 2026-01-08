package Predefined_Classes_and_Methods;

import java.util.Random;

public class Lab4_Math {
    
    public static void main(String[] args) {
        Random rng = new Random(20);
        Random DND = new Random();
        int GESUS;
        
        double a = 3.0, b = 4.0;
        double c = Math.sqrt(Math.pow(a,2) + Math.pow(b, 2));
        System.out.println("Hypotenuse:" + c);
        System.out.print("Random sequence (Seed 20):");
        for (int i = 0; i < 5; i++) {
            GESUS = rng.nextInt(100);
            System.out.print(GESUS);
            System.out.print(" ");
        }
        System.out.println("");
        int D6;
        D6 = DND.nextInt(6)+1;
        System.out.println("D6 Result:" + D6);


    }
}
