package com.capgemini.training.arrays.Level1;

import java.util.Scanner;

public class StorePositiveNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Create a double array of 10 elements, total initialized to 0.0, and index at 0
        double[] numbers = new double[10];
        double total = 0.0;
        int index = 0;

        System.out.println("Enter positive numbers (up to 10). Enter 0 or a negative number to stop:");

        // 2. Infinite while loop
        while (true) {
            // 4. Break if index reaches 10
            if (index == 10) {
                break;
            }

            double input = scanner.nextDouble();

            // 3. Break if user enters 0 or a negative number
            if (input <= 0) {
                break;
            }

            // 5. Store valid number in the array and increment index
            numbers[index] = input;
            index++;
        }

        // 6. Loop through stored elements and add each to total
        System.out.println("\nStored numbers:");
        for (int i = 0; i < index; i++) {
            System.out.println(numbers[i]);
            total += numbers[i];
        }

        // 7. Display the total value
        System.out.println("Total sum: " + total);

        scanner.close();
    }
}