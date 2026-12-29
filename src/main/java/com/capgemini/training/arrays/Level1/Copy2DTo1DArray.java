package com.capgemini.training.arrays.Level1;

import java.util.Scanner;

public class Copy2DTo1DArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Take user input for rows and columns, create 2D array, and read elements
        System.out.print("Enter number of rows: ");
        int rows = scanner.nextInt();
        System.out.print("Enter number of columns: ");
        int columns = scanner.nextInt();

        if (rows <= 0 || columns <= 0) {
            System.out.println("Error: Rows and columns must be positive integers.");
            scanner.close();
            return;
        }

        int[][] matrix = new int[rows][columns];
        System.out.println("Enter elements of the " + rows + "x" + columns + " matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = scanner.nextInt();
            }
        }

        // 2. Create a 1D array of size rows * columns
        int[] array = new int[rows * columns];

        // 3 & 4. Define index variable and loop through 2D array using nested loops
        int index = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                array[index] = matrix[i][j];
                index++;
            }
        }

        // Print the copied 1D array
        System.out.println("\nCopied 1D array elements:");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();

        scanner.close();
    }
}