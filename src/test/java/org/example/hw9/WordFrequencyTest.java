package org.example.hw9;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class WordFrequencyTest {

    static Stream<Arguments> wordFrequency() {
        Map<String, Integer> word = new HashMap<>();
        word.put("the", 2);
        word.put("and", 1);
        word.put("cat", 1);
        word.put("hat", 1);
        Map<String,Integer> phrase = new HashMap<>();
        phrase.put("hi",2);
        Map<String,Integer> school = new HashMap<>();
        school.put("școala",2);
        school.put("e",1);
        school.put("bună",1);
        return Stream.of
                (Arguments.arguments(word, "The cat and the hat"),
                Arguments.arguments(phrase,"Hi hi"),
                Arguments.arguments(school,"Școala e bună școala"));
    }

    @ParameterizedTest(name = "{0}->{1}")
    @MethodSource("wordFrequency")
    void countWords(Map<String, Integer> expected, String frase) {
        assertEquals(expected, WordFrequency.countWords(frase));
    }
}