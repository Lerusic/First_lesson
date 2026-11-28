package org.example.hw5;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorTest {

    @ParameterizedTest( name = "{0} -> {1}")
    @CsvSource(
            {
            "A, 100",
            "A,90",
            "B,89",
            "B,80",
            "C,79",
            "C,70",
            "D,69",
            "D,60",
            "F,50",
            "F,0",
            "Invalid, -1",
            "Invalid, 101",
    }
    )
    void grade(String expected, int score) {
        assertEquals(expected,GradeCalculator.grade(score));
    }
}