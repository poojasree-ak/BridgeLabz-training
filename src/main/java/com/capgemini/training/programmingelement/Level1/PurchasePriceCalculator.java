package com.capgemini.training.programmingelement.Level1;

import java.util.Scanner;
public class PurchasePriceCalculator {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter unit price:");
        double unitPrice = input.nextDouble();

        System.out.println("Enter quantity:");
        int quantity = input.nextInt();

        double totalPrice = unitPrice * quantity;

        System.out.println("The total purchase price is INR "+ totalPrice + " if the quantity is " + quantity + " and unit price is INR " + unitPrice);

        input.close();
    }
}