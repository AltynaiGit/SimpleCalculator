package org.example;

public class SimpleCalculator {
    int number1;
    int number2;

    public void printNumbers() {
        System.out.println("Number1: " + number1 + ". Number2: " + number2);
    }

    public void sum() {
        int sum = number1 + number2;
        System.out.println("Sum: " + sum);
    }

    public void difference() {
        int difference = number1 - number2;
        System.out.println("Difference: " + difference);
    }
}
