package org.example.hw8;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CountVowelsTest {

    @ParameterizedTest(name ="{0} -> {1}")
    @CsvSource({
            "2, Java",
            "5,AEIOU",
            "0,bcd",
            "0,' '",
            "19,pneumonoultramicroscopicsilicovolcaniconioză"

    })
    void countVowels(int expected, String word) {
        assertEquals(expected,CountVowels.countVowels(word));
    }
}