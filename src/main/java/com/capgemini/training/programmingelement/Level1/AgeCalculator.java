package com.capgemini.training.programmingelement.Level1;

public class AgeCalculator{
  public static void main(String[] args){
  
    String name = "Harry";
	int birthAge = 2000;
	int currentAge = 2024;
	
	int totalAge = currentAge - birthAge;

    System.out.println( name + "'s age in " + currentAge + " is " + totalAge );
  }
}

