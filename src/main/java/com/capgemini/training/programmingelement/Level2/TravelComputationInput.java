package com.capgemini.training.programmingelement.Level2;

import java.util.Scanner;
public class TravelComputationInput {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter from city: ");
        String fromCity = sc.nextLine();

        System.out.print("Enter via city: ");
        String viaCity = sc.nextLine();

        System.out.print("Enter destination city: ");
        String toCity = sc.nextLine();

        System.out.print("Enter distance from first to via city: ");
        double fromToVia = sc.nextDouble();

        System.out.print("Enter distance from via to final city: ");
        double viaToFinalCity = sc.nextDouble();

        System.out.print("Enter first travel time in minutes: ");
        int time1 = sc.nextInt();

        System.out.print("Enter second travel time in minutes: ");
        int time2 = sc.nextInt();

        double totalDistance = fromToVia + viaToFinalCity;
        int totalTime = time1 + time2;

        System.out.println("Name: " + name);
        System.out.println("Travel route: " + fromCity + " to "+ viaCity + " to " + toCity);
        System.out.println("Total distance is " + totalDistance + " miles");
        System.out.println("Total time is " + totalTime + " minutes");

        sc.close();
    }
}
