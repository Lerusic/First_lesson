package org.example.hw1;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class Even_OddTest {

    @ParameterizedTest( name = "{0} -> {1}")
    @CsvSource( {
            "Even,2",
            "Odd,7",
            "Even,0",
            "Even, -4",
            "Odd, -3",
            "Odd, -1",
            "Odd, 2147483647",
            "Even,-2147483648",
            "Even, 4.0"

    } )
    void evenOdd(String expected , double number) {
        assertEquals(expected,Even_Odd.evenOdd(number));
    }
}