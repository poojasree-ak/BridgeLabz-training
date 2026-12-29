package com.capgemini.training.controlFlow1;

import java.util.Scanner;
public class NaturalNumberSumFor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number >= 1) {
            int formulaSum = number * (number + 1) / 2;
            int forSum = 0;

            for (int i = 1; i <= number; i++) {
                forSum = forSum + i;
            }

            System.out.println("Sum using formula is " + formulaSum);
            System.out.println("Sum using for loop is " + forSum);

            if (formulaSum == forSum) {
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
