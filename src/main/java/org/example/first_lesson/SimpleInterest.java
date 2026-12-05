package org.example.first_lesson;

public class SimpleInterest {

    public static double simpleInterest(double amount, double percentage, double period) {
        return Math.ceil(amount * (percentage / 100 * period));
    }
}
