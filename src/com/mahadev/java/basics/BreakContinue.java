package com.mahadev.java.basics;

public class BreakContinue {
    public static void main(String[] args) {
        // break: stop loop entirely
        for (int i = 1; i <= 10; i++) {
            if (i == 5) break;
            System.out.println(i); // prints 1,2,3,4
        }

        System.out.println();

        // continue: skip one iteration
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) continue;
            System.out.println(i); // prints only odd: 1,3,5,7,9
        }

        System.out.println();

        // Find first prime > 1
        for (int n = 2; ; n++) {
            boolean isPrime = true;
            for (int d = 2; d * d <= n; d++) {
                if (n % d == 0) { isPrime = false; break; }
            }
            if (isPrime) {
                System.out.println("First prime: " + n);
                break;
            }
        }
    }
}   
