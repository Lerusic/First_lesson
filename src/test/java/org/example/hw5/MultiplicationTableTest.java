package org.example.hw5;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class MultiplicationTableTest {

    @ParameterizedTest( name = "{0}->{1}->{2}")
    @CsvSource(
            {
                    "7 x 1 = 7,7,1",
                    "7 x 10 = 70,7,10",
                    "1 x 10 = 10,1,10",
                    "0 x 5 = 0,0,5",
                    "7 x 2 = 14,7,2",
                    "12 x 10 = 120,12,10",
                    "214748365 x 10 = 2147483650,214748365,10",
                    "-3 x 2 = -6,-3,2"

    }
    )
    void tableLine(String expected, int first, int second) {
        assertEquals(expected,MultiplicationTable.tableLine(first,second));
    }
}