package com.mahadev.java.interviewquestions;

public class ReverseString {
	public static void main(String[] args) {
		String string = "Reverse String";
		reverseString(string);
		reverseString2(string);
	}
	public static void reverseString(String string) {
		String reversedString = " ";
		System.out.println("String is: "+ string);
		for(int i = string.length()-1 ; i>=0;i--) {
			reversedString = reversedString+ string.charAt(i);
		}
		System.out.println("Reversed String is: "+ reversedString);
	}
	
	public static void reverseString2(String string) {
		String reversedString = "";
		System.out.println("String is: "+ string);
		String arr[]= string.split("");
		for(int i = arr.length-1 ; i>=0;i--) {
			reversedString = reversedString+ arr[i];
		}
		System.out.println("Reversed String is: "+ reversedString);
	}
}
