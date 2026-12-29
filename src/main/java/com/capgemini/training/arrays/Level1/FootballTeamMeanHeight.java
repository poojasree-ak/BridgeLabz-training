package com.capgemini.training.arrays.Level1;

import java.util.Scanner;

public class FootballTeamMeanHeight {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 2. Create a double array named heights of size 11 and read user inputs
        double[] heights = new double[11];
        System.out.println("Enter the heights of 11 football players:");
        for (int i = 0; i < heights.length; i++) {
            heights[i] = scanner.nextDouble();
        }

        // 3. Find the sum of all elements in the array
        double sum = 0.0;
        for (int i = 0; i < heights.length; i++) {
            sum += heights[i];
        }

        // 1 & 4. Calculate mean = sum / 11 and print it
        double mean = sum / 11.0;
        System.out.println("Mean height of the football team: " + mean);

        scanner.close();
    }
}
