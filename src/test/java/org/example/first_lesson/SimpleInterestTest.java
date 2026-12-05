package org.example.first_lesson;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class SimpleInterestTest {

    @ParameterizedTest(name = "{0} ->{1} -> {2} -> {3}")
    @CsvSource(
            {
                    "50.0,1000,5,1",
                    "52.5,1050,5,1",
                    "70.0,1000,3.5,2",
                    "75.0,1000,5,1.5",
                    "50.00,999.99,5,1",
                    "30000000.00,10000000,10,30",
                    "0.0,1000,0,5",
                    "0.0,1000,5,0",
                    ",1,1000,-5,",
                    ",1,-1000,-5",
                    ",1,1000,0.05",

            }
    )
    void simpleInterest(double expected, double first, double second, double third) {
        assertEquals(expected,SimpleInterest.simpleInterest(first,second, third));
    }
}