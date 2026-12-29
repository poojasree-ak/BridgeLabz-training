package com.capgemini.training.arrays.Level1;

import java.util.Scanner;

public class VotingEligibility {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] ages = new int[10];

        System.out.println("Enter the age if 10 students :");

        for(int i=0;i<ages.length; i++){
            System.out.println("Enter age for student " +(i + 1) + ": ");
            ages[i] = scanner.nextInt();
        }
        System.out.println("\n---Voting Eligibility Results ---");

        for(int i = 0 ; i<ages.length; i++){
            if(ages[i] < 0){
                System.out.println("Invalid age: " + ages[i]);
            } else if(ages[i] >= 18){
                System.out.println("The student with the age " + ages[i] + "can vote . ");
            }else {
                System.out.println("The student with the age " + ages[i] + "cannot vote . ");
            }
        }

        scanner.close();


    }
}
