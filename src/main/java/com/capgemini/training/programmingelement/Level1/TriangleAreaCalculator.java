package com.capgemini.training.programmingelement.Level1;

import java.util.Scanner;
public class TriangleAreaCalculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter base in inches:");
        double base = input.nextDouble();

        System.out.println("Enter height in inches:");
        double height = input.nextDouble();

        double areaInches = 0.5 * base * height;

        double areaCm = areaInches * 2.54 * 2.54;

        System.out.println("The area of triangle in square inches is " + areaInches + " and square centimeters is " + areaCm);

        input.close();
    }
}