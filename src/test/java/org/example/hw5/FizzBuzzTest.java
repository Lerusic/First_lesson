package org.example.hw5;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FizzBuzzTest {

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource(
            {
                    "1, 1",
                    "Fizz, 3",
                    "Buzz, 5",
                    "FizzBuzz, 15",
                    "FizzBuzz, 30",
                    "98, 98",
                    "2, 2",
                    "Fizz, 9",
                    "Buzz, 25",
                    "FizzBuzz, 45",
                    "13, 13",
                    "Buzz, 100",
                    "FizzBuzz, 0",
                    "FizzBuzz, -15",
            }
    )
    void shouldReturnFizzFor3(String expectedResult, int input) {
        assertEquals(expectedResult, FizzBuzz.fizzBuzz(input));
    }
    @Test
    void shouldThrowExceptionFor666(){
        assertThrows(IllegalArgumentException.class,() ->FizzBuzz.fizzBuzz(666));
    }
    @Test
    void shouldThrowExceptionFor6661(){
        assertThrows(IllegalArgumentException.class,() ->FizzBuzz.fizzBuzz(665));
    }
    @Test
    void shouldThrowExceptionFor6662(){
        assertThrows(NullPointerException.class,() ->FizzBuzz.fizzBuzz(666));
    }
}