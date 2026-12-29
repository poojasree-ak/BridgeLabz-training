package com.capgemini.training.basis;

import java.util.Scanner;
public class KilometerToMiles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter distance in kilometers: ");
        double kilometers = sc.nextDouble();

        double miles = kilometers * 0.621371;

        System.out.println("Distance in kilometers is " + kilometers + " and in miles is " + miles);
        sc.close();
    }
}
