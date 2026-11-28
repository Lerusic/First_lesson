package org.example.hw9;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class WordFrequencyTest {

    @ParameterizedTest(name = "{0}->{1}")
    @CsvSource ({
            "the=2 and=1 cat=1 hat=1, The cat and the hat ! ",
            "hi=2, Hi hi ",
            " , ",
            "școala=2 e=1 bună=1, Școala e bună, școala!"
    })
    void countWords(Map<String, Integer> expected, String frase) {
        assertEquals(expected, WordFrequency.countWords(frase));
    }
}