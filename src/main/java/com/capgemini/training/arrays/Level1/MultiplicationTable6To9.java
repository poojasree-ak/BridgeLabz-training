package com.capgemini.training.arrays.Level1;

import java.util.Scanner;

public class MultiplicationTable6To9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Take integer input and define multiplicationResult array for 6 to 9 (4 values)
        System.out.print("Enter an integer number: ");
        int number = scanner.nextInt();
        int[] multiplicationResult = new int[4];

        // 2. Loop from 6 to 9 and store results in the array
        for (int i = 6; i <= 9; i++) {
            multiplicationResult[i - 6] = number * i;
        }

        // 3. Display results in the format number * i = ___
        for (int i = 6; i <= 9; i++) {
            System.out.println(number + " * " + i + " = " + multiplicationResult[i - 6]);
        }

        scanner.close();
    }
}