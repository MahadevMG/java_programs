package com.mahadev.java.interviewquestions;

public class RemoveVowelsAndReverse {
	public static void main(String[] args) {
		System.out.println("Reversed String after removing wovels: "+ removeWovelsAndReverse("Persistant Systems"));
	}
	public static String removeWovelsAndReverse(String s) {
		String result = "";
		String string2 = s.toLowerCase();
		String[] arrString = string2.split("");
		String vowelString = "aeiou";
		String reversedString = "";
		for (int i = 0; i < arrString.length; i++) {
		    if (!vowelString.contains(arrString[i])) {
		       result= result.concat(arrString[i]);
		    }
		}
		for(int i =  result.length()-1; i>=0; i--) {
			reversedString+=result.charAt(i);
		}
		return reversedString;
	}
}
