package org.example.hw9;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class BracketValidatorTest {

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource ({
            "true,([]{})",
            "true,(a+b)*[c]",
            "false,(]",
            "false,(",
            "false,)"
    })

    void isValid(boolean expected, String example) {
        assertEquals(expected,BracketValidator.isValid(example));
    }
}