package com.mahadev.java.interviewquestions;

public class PrimeNumbers {
	public static void main(String[] args) {
		isPrime(13);
	}
	public static void isPrime(int n) {
	    boolean isPrime = true;          
	    for (int i = 2; i < n / 2; i++) { 
	        if (n % i == 0) {
	            isPrime = false;          
	            break;
	        }
	    }
	    if (isPrime) {
	        System.out.println("Given number " + n + " is prime");
	    } else {
	        System.out.println("Given number " + n + " is not prime");
	    }
	} 
}
