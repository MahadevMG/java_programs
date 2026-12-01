package com.mahadev.java.interviewquestions;

public class Palindrome {
	public static void main(String[] args) {
		int num = 12321;
		System.out.println("Is Given String Palindrome? : "+ isPalindrome(num));
	}
    public static boolean isPalindrome(int number) {
    	int rem;
    	int reversed=0;
    	int original = number;
    	while(number!=0) {
    		rem = number%10;
    		reversed= reversed*10+rem;
    		number= number/10;
    	}
    	if(original == reversed) {
    		return true;
    	}
    	return false;
    }
}
