package org.example.hw8;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class PalindromeTest {

    @ParameterizedTest ( name = "{0} -> {1}")
    @CsvSource({
            "true, level",
            "true, Anna",
            "true, Natan",
            "false, A man a plan a canal Panama",
            "false, Java",
            "true, a",
            "true, ''"

    })

    void isPalindrome(boolean expected,String words) {
        assertEquals(expected,Palindrome.isPalindrome(words));
    }
}