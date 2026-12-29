package com.capgemini.training.programmingelement.Level1;

import java.util.Scanner;

public class UserDiscountCalculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter student fee:");
        double fee = input.nextDouble();

        System.out.println("Enter discount percentage:");
        double discountPercent = input.nextDouble();

        double discount = (fee * discountPercent) / 100;

        double discountedFee = fee - discount;

        System.out.println("The discount amount is INR " + discount
                + " and final discounted fee is INR " + discountedFee);

        input.close();
    }
}