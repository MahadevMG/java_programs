package com.mahadev.java.basics;


public class NestedLoops {
    public static void main(String[] args) {
        // Multiplication table (1-5)
        for (int i = 1; i <= 10; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print(i * j + "\t");
            }
            System.out.println();
        }

        System.out.println();

        // Pyramid pattern
        int rows = 5;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}   