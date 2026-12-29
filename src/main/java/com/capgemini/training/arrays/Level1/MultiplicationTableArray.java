package com.capgemini.training.arrays.Level1;

import java.util.Scanner;

public class MultiplicationTableArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Get an integer input and define an array for results from 1 to 10
        System.out.print("Enter an integer number: ");
        int number = scanner.nextInt();
        int[] table = new int[10];

        // 2. Run a loop from 1 to 10 and store results in the array
        for (int i = 1; i <= 10; i++) {
            table[i - 1] = number * i;
        }

        // 3. Display results from the array in the format number * i = ___
        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " * " + i + " = " + table[i - 1]);
        }

        scanner.close();
    }
}