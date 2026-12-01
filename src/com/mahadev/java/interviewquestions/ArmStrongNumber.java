package com.mahadev.java.interviewquestions;

public class ArmStrongNumber {
	public static void main(String[] args) {
		armstrongNumber(153);
	}
	public static void armstrongNumber(int number) {
	    int original = number;   
	    int sum = 0;
	    int rem;
	    while (number != 0) {
	        rem = number % 10;
	        sum = sum + rem * rem * rem;   
	        number = number / 10;
	    }
	    if (original == sum) {             
	        System.out.println("Armstrong");
	    } else {
	        System.out.println("Not Armstrong");
	    }
	}   
}
