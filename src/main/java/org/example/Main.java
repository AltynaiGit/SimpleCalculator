package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        SimpleCalculator printNumbers = new SimpleCalculator();
        printNumbers.number1 = 2;
        printNumbers.number2 = 8;

        printNumbers.printNumbers();
        printNumbers.sum();
        printNumbers.difference();
    }
}

