package com.example;

public class App {

    public static int factorial(int n) {
        if (n < 0)
            throw new IllegalArgumentException();

        int result = 1;

        for (int i = 1; i <= n; i++)
            result *= i;

        return result;
    }

    public static boolean isPalindrome(String str) {
        return str.equalsIgnoreCase(
            new StringBuilder(str).reverse().toString()
        );
    }

    public static void main(String[] args) {
        System.out.println("Factorial: " + factorial(5));
        System.out.println("Palindrome: " + isPalindrome("madam"));
    }
}