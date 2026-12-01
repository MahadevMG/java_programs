package com.mahadev.java.basics;

public class DoWhileLoop {
    public static void main(String[] args) {
        // Runs at least once even if condition is false
        int i = 10;
        do {
            System.out.println("i = " + i); // prints once even though i > 5
            i++;
        } while (i <= 5);

        // print digits of a number in  reverse order
        int num = 34567;
        do {
            System.out.print(num % 10 + " ");
            num /= 10;
        } while (num > 0);
        System.out.println();
    }
}   
