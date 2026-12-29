package com.capgemini.training.controlFlow1;

import java.util.Scanner;
public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter years of service: ");
        int yearsOfService = sc.nextInt();

        if (yearsOfService > 5) {
            double bonus = salary * 5 / 100;
            System.out.println("Employee bonus is INR " + bonus);
        } else {
            System.out.println("Employee is not eligible for bonus.");
        }
        sc.close();
    }
}
