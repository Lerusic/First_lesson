package org.example.hw5;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class SumOfDigitsTest {

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource({
            "26,8765",
            "6,123",
            "7,7",
            "0,0",
            "1,1000",
            "27,999",
            "5,-123",
            "1,10",
            "10,505",
            "18,99",
            "4,-5",
            "46,2147483647",
            "46,-214748364"

    })
    void sumOfDigits(int expected, int number) {
        assertEquals(expected, SumOfDigits.sumOfDigits(number));
    }
}