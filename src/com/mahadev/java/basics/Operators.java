package com.mahadev.java.basics;

public class Operators {
    public static void main(String[] args) {
        int a = 17, b = 5;

        // Arithmetic
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));       // 3 (integer division)
        System.out.println("a % b = " + (a % b));       // 2 (remainder)

        // Comparison
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        System.out.println("a > b: " + (a > b));
        System.out.println("a <= b: " + (a <= b));

        // Logical
        System.out.println("a > 10 && b > 2: " + (a > 10 && b > 2));
        System.out.println("a > 10 || b > 20: " + (a > 10 || b > 20));
        System.out.println("!(a > 10): " + (!(a > 10)));

        // Increment / Decrement
        int x = 10;
        System.out.println("x++ = " + (x++)); // prints 10, then x becomes 11
        System.out.println("++x = " + (++x)); // x becomes 12, prints 12
    }
}   