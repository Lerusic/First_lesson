package org.example.hw1;

import java.util.Scanner;

public class Calculator {

    public static double calculator(double first, double second, String symbol) {
        if (symbol.equals("+")) {
            return first + second;
        }
        if (symbol.equals("-")) {
            return first - second;
        }
        if (symbol.equals("*")) {
            double result = first * second;
            return result;
        }
        if (symbol.equals("/")) {
            if (second == 0) {
                return 0;
            } else {
                return first / second;
            }
        }
        return 0;
    }
}
