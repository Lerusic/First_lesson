
package org.example.first_lesson;

import java.util.Scanner;

public class Simplify {

    public static int biggerNumber(int first, int second, int third) {
        if (first >= second && first >= third) {
            return first;
        }
        if (second >= third) {
            return second;
        } else {
            return third;
        }
    }


}



