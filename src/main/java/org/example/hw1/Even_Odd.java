package org.example.hw1;

import java.util.Scanner;

public class Even_Odd {

    public static String evenOdd(double number)
    {
        double even = number % 2;
        if (even == 0) {
            return "Even";
        }
        else {
            return "Odd";
        }
    }

}

