package org.example.hw5;

public class FizzBuzz {

    public static String fizzBuzz(int n) {
        if (n==666){
            throw new IllegalArgumentException("666 is not allowed");
        }
        int f = n % 3;
        int b = n % 5;
        if (f == 0 && b == 0)
            return "FizzBuzz";
        if (f == 0) {
            return "Fizz";
        }
        if (b == 0) {
            return "Buzz";
        }
        return String.valueOf(n);
    }
}
