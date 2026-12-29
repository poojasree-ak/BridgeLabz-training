package com.capgemini.training.controlFlow2;

import java.util.Scanner;
public class PowerCalculationWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        System.out.print("Enter power: ");
        int power = sc.nextInt();
        long result = 1;
        int counter = 0;
        if (number > 0 && power >= 0) {
            while (counter < power) {
                result = result * number;

                counter++;
            }
            System.out.println("Result: " + result);

        } else {
            System.out.println("Enter a positive number and non-negative power");
        }

        sc.close();
    }
}
