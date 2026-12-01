package com.mahadev.java.interviewquestions;

public class SumOfNumbers {

	public static void main(String[] args) {
		int  num = 1234;
		System.out.println("Sum of Numbers is: "+ sumOfNumbers(num));
	}
	public static int sumOfNumbers(int num) {
		int sum=0;
		int rem;
		while(num!=0) {
			rem = num%10;
			sum+=rem;
			num/=10;
		}
		return sum;
	}

}
