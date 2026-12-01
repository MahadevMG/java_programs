package com.mahadev.java.interviewquestions;

public class ReverseNumber {
	public static void main(String[] args) {
		int num=1234;
		System.out.println("ReversZed Number of "+ num+ "is: "+ reverseNumber(num));
		reverseNumber2(num);
	}
	public static int reverseNumber(int num) {
		int rem;
		int reversed=0;
		while(num!=0) {
			rem = num %10;
			reversed = reversed*10+rem;
			num/= 10;
		}
		return reversed;
	}
	
	public static void  reverseNumber2(int num) {
		String string = Integer.toString(num);
		String[] arr = string.split("");
		for(int i = arr.length-1; i>=0; i--) {
			System.out.print(arr[i]);
		}
	}
}
