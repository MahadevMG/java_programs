package com.mahadev.java.interviewquestions;

public class Factorial {
	public static void main(String[] args) {
		factorial(10);
		System.out.println("Factorial : "+ factorial2(10));
		System.out.println("Factorial : "+ factorial3(10));
	}
	public static void factorial(int num) {
		int factorial = 1;
		if(num == 0) {
			System.out.println("Factorial Of " + num + "is: "+ factorial);
		}
		for(int i = num; i>=1; i--) {
			factorial*=i;
		}
		System.out.println("Factorial of "+ num+" is: "+ factorial);
	}
	
	public static int factorial2(int num) {
		if(num<=1) {
			return 1;
		}
		return num* factorial2(num-1);
	}
	
	public static int factorial3(int num) {
		int factorial = 1;
		if(num<=1) {
			return factorial;
		}
		while(num!=0) {
			factorial*=num;
			num--;
		}
		return factorial;
	}

}
