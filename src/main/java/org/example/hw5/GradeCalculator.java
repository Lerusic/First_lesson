package org.example.hw5;

public class GradeCalculator {
    public static String grade(int score) {
        if (score > 89 && score < 101) {
            return "A";
        }
        if (score > 79 && score < 90) {
            return "B";
        }
        if (score > 69 && score < 80) {
            return "C";
        }
        if (score > 59 && score < 70) {
            return "D";
        }
        if (score > -1 && score < 60) {
            return "F";
        } else {
            return "Invalid";
        }
    }

}
