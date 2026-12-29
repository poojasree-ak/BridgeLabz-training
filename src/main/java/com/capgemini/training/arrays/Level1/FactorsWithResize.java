package com.capgemini.training.arrays.Level1;

import java.util.Scanner;

public class FactorsWithResize {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Take input for a number
        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();

        if (number <= 0) {
            System.out.println("Error: Please enter a positive integer greater than 0.");
            scanner.close();
            return;
        }

        // 2. Initialize maxFactor = 10, factors array, and index
        int maxFactor = 10;
        int[] factors = new int[maxFactor];
        int index = 0;

        // 3 & 4. Loop from 1 to number, find factors, and double capacity when full
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                if (index == maxFactor) {
                    maxFactor = maxFactor * 2;
                    int[] temp = new int[maxFactor];
                    for (int j = 0; j < index; j++) {
                        temp[j] = factors[j];
                    }
                    factors = temp;
                }
                factors[index] = i;
                index++;
            }
        }

        // 5. Display the factors stored in the array
        System.out.println("\nFactors of " + number + ":");
        for (int i = 0; i < index; i++) {
            System.out.print(factors[i] + " ");
        }
        System.out.println();

        scanner.close();
    }
}
