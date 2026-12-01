package com.mahadev.java.basics;

public class ForLoop {
    public static void main(String[] args) {
        // Print 1 to 10
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }

        // Sum of 1 to 100
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum += i;
        }
        System.out.println("Sum of 1 to 100 = " + sum);
    }
}   