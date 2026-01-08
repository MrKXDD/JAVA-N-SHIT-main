package Predefined_Classes_and_Methods;

import java.util.Scanner;
import java.util.Arrays;

public class Lab4_Arrays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[5];
        System.out.println("Enter 5 integers:");
        for (int i = 0; i < 5; i++) {
            System.out.println("Value " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        Arrays.sort(numbers);
        System.out.println("Sorted Array:" + Arrays.toString(numbers));

        System.out.println("Enter a number to search for:");
        int target = input.nextInt();
        System.out.println("Found " + target + " at sorted  index: " + Arrays.binarySearch(numbers, target));
    }
}
