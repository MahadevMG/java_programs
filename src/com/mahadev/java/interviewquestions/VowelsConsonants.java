package com.mahadev.java.interviewquestions;

public class VowelsConsonants {
	public static void main(String[] args) {
		vowelsAndConsonants("Persistant");
		vowelsAndConsonants2("Persistant");
	}
	public static void vowelsAndConsonants(String s) {
		int vowelCount= 0;
		int consonantCount=0;
		String string = s.toLowerCase();
		for(int i =0; i< string.length(); i++) {
			char ch = string.charAt(i);
			if(ch=='a'|| ch=='e'|| ch=='i' || ch=='o'|| ch=='u') {
				vowelCount++;
			}else {
				consonantCount++;
			}
		}
		System.out.println("Vowel count is: "+ vowelCount+ " And Consonants Count is: "+ consonantCount);
	}
	
	public static void vowelsAndConsonants2(String s) {
		String string = s.toLowerCase();
		String vowelString = "aeiou";
		int vowelCount= 0;
		int consonantCount=0;
		String[] arr = string.split("");
		for( int i =0; i<arr.length; i++) {
			if(vowelString.contains(arr[i])) {
				vowelCount++;
			}else {
				consonantCount++;
			}
		}
		System.out.println("Vowel count is: "+ vowelCount+ " And Consonants Count is: "+ consonantCount);
	}
}
