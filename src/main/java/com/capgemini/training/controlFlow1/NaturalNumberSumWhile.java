package com.capgemini.training.controlFlow1;

import java.util.Scanner;
public class NaturalNumberSumWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number >= 1) {
            int formulaSum = number * (number + 1) / 2;

            int i = 1;
            int whileSum = 0;

            while (i <= number) {
                whileSum = whileSum + i;
                i++;
            }

            System.out.println("Sum using formula is " + formulaSum);
            System.out.println("Sum using while loop is " + whileSum);

            if (formulaSum == whileSum) {
                System.out.println("Both results are equal.");
            } else {
                System.out.println("Both results are not equal.");
            }

        } else {
            System.out.println("Please enter a natural number.");
        }

        sc.close();
    }
}
