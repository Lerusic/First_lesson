package org.example.hw1;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @ParameterizedTest(name = "{0} -> {1} -> {2} -> {3}")
    @CsvSource(
            {
                    "5.0,2,3,+",
                    "-5.0,5,10,-",
                    "3.5,7,2,/",
                    "0.0,0,-5,*",
                    "0.3,0.1,0.2,+",

    }
    )
     void calculator(double expected, double first, double second, char symbol) {
        assertEquals(expected,Calculator.calculator(first,second, String.valueOf(symbol)));
    }
}