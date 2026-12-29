package com.capgemini.training.arrays.Level1;

import java.util.Scanner;

public class NumberClassification {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Define an integer array of 5 elements and get user input
        int[] numbers = new int[5];
        System.out.println("Enter 5 integer numbers:");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = scanner.nextInt();
        }

        // 2 & 3. Loop through the array using length and check sign / even-odd
        for (int i = 0; i < numbers.length; i++) {
            int current = numbers[i];
            if (current > 0) {
                if (current % 2 == 0) {
                    System.out.println(current + " is positive and even.");
                } else {
                    System.out.println(current + " is positive and odd.");
                }
            } else if (current < 0) {
                System.out.println(current + " is negative.");
            } else {
                System.out.println(current + " is zero.");
            }
        }

        // 4. Compare the first and last element of the array
        int first = numbers[0];
        int last = numbers[numbers.length - 1];

        if (first == last) {
            System.out.println("The first element (" + first + ") and last element (" + last + ") are equal.");
        } else if (first > last) {
            System.out.println("The first element (" + first + ") is greater than the last element (" + last + ").");
        } else {
            System.out.println("The first element (" + first + ") is less than the last element (" + last + ").");
        }

        scanner.close();
    }
}