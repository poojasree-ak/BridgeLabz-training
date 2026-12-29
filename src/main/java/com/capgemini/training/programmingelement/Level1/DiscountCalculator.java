package com.capgemini.training.programmingelement.Level1;

public class DiscountCalculator {

    public static void main(String[] args) {

        double fee = 125000;
        double discountPercent = 10;

        double discount = (fee * discountPercent) / 100;

        double discountedPrice = fee - discount;

        System.out.println("The discount amount is INR " + discount + "\nThe final fee to be paid is INR " + discountedPrice);

    }
}