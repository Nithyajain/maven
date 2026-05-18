package com.alvas;

public class App {

    public int factorial(int n) {
        int fact = 1;

        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        return fact;
    }

    public static void main(String[] args) {
        App app = new App();

        int number = 5;
        int result = app.factorial(number);

        System.out.println("Factorial of " + number + " = " + result);
        System.out.println("Application executed successfully!");
    }
}