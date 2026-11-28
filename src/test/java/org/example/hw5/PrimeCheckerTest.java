package org.example.hw5;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class PrimeCheckerTest {

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource(
            {
                    "true,2",
                    "true,3",
                    "false,4",
                    "true,17",
                    "true,97",
                    "false, 1",
                    "false,0",
                    "false,-7",
                    "false,9",
                    "false,25",
                    "false,49",
                    "false,91",
                    "false,-2",
                    "true,2147483647",
                    "false,214748364"

            })
    void isPrime(boolean expected, int prime) {
        assertEquals(expected, PrimeChecker.isPrime(prime));
    }
}