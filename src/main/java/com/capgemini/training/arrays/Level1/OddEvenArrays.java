package com.capgemini.training.arrays.Level1;

import java.util.Scanner;

public class OddEvenArrays {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Get integer input and verify it is a natural number (1, 2, 3, ...)
        System.out.print("Enter a natural number: ");
        int number = scanner.nextInt();

        if (number <= 0) {
            System.out.println("Error: Please enter a valid natural number greater than 0.");
            scanner.close();
            return;
        }

        // 2. Create even and odd arrays of size number / 2 + 1
        int size = number / 2 + 1;
        int[] evenNumbers = new int[size];
        int[] oddNumbers = new int[size];

        // 3. Initialize even and odd index variables to 0
        int evenIndex = 0;
        int oddIndex = 0;

        // 4. Iterate from 1 to number and store in the matching array
        for (int i = 1; i <= number; i++) {
            if (i % 2 == 0) {
                evenNumbers[evenIndex] = i;
                evenIndex++;
            } else {
                oddNumbers[oddIndex] = i;
                oddIndex++;
            }
        }

        // 5. Print odd and even numbers using their index counters
        System.out.println("\nOdd numbers:");
        for (int i = 0; i < oddIndex; i++) {
            System.out.print(oddNumbers[i] + " ");
        }

        System.out.println("\n\nEven numbers:");
        for (int i = 0; i < evenIndex; i++) {
            System.out.print(evenNumbers[i] + " ");
        }
        System.out.println();

        scanner.close();
    }
}