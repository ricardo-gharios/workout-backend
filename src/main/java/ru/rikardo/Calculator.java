package ru.rikardo;

public class Calculator {

    public int add(int first, int second) {
        return first + second;
    }

    public int subtract(int first, int second) {
        return first - second;
    }

    public int divide(int first, int second) {
        if (second == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return first / second;
    }

    public int multiply(int first, int second) {
        return first * second;
    }
}
