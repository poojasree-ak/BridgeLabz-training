package com.capgemini.training.controlFlow3;

import java.util.Scanner;
public class BMICalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

         System.out.print("Enter weight in kg: ");
        double weight = sc.nextDouble();

        System.out.print("Enter height in cm: ");
        double height = sc.nextDouble();

        if (weight <= 0 || height <= 0) {
            System.out.println("Enter valid weight and height");
        } else {
            double heightInMeter = height / 100;

            double bmi = weight / (heightInMeter * heightInMeter);

            System.out.printf("BMI: %.2f%n", bmi);

            if (bmi < 18.5) {
                System.out.println("Status: Underweight");
            }
            else if (bmi < 25.0) {
                System.out.println("Status: Normal");
            }
            else if (bmi < 40.0) {
                System.out.println("Status: Overweight");
            }
            else {
                System.out.println("Status: Obese");
            }
        }
        sc.close();
    }
}
