package org.example.hw8;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class ReverseWordsTest {

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource({
            "Thank you sir, sir you Thank",
            "I love Java, Java love I",
            "Hello,Hello",
            " \" \" ,\" \" "
    })
    void reverseWords(String expected, String reverse) {
        assertEquals(expected,ReverseWords.reverseWords(reverse));
    }
}