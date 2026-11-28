package org.example.hw5;

import java.util.Scanner;
public class MultiplicationTable {
    public static String tableLine(int n, int i) {
        long r = (long) n * i;
        String result = n + " x " + i + " = " + r;
        return result;
    }
    public static void printTable(int n) {
        for (int i = 1; i < 11; i++) {
            System.out.println(tableLine(n, i));
        }
    }
}