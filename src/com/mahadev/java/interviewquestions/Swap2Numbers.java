package com.mahadev.java.interviewquestions;


public class Swap2Numbers {
	public static void main(String[] args) {
		int a =10;
		int b = 20;
		System.out.println("Numbers before Swap a= "+ a+ "and b is: " + b);
		int swapped[] = swap(a, b);
		int swapped2[] = swapWithoutTemp(a, b);
		System.out.println("Numbers after swap a: " + swapped[0]+" and b: "+ swapped[1]);
		System.out.println("Numbers after swap a: " + swapped2[0]+" and b: "+ swapped2[1]);	
	}
	public static int[] swap( int a, int b) {
		int temp = a;
		a=b;
		b= temp;
		
		return new int[] {a,b};
	}
	
	public static int[] swapWithoutTemp(int a, int b) {
		a = a+b;
		b = a-b;
		a = a-b;
		return new int[] {a,b};
	}
}
