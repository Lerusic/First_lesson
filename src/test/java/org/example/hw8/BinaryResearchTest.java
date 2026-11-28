package org.example.hw8;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class BinaryResearchTest {

    @ParameterizedTest(name = "target {1} in [{0}] -> {2}")
    @CsvSource({
            "'1, 3, 5, 7, 9',1,0",
            "'1, 3, 5, 7, 9',9,4",
            "'1, 3, 5, 7, 9',5,2",
            "'1, 3, 5, 7, 9',4,-1",
            "'1, 3, 5, 7, 9',0,-1",
            "'1, 3, 5, 7, 9',10,-1",
            "'5',5,0",
            "'',5,-1"

    })
    void binarySearch(int [] expected, int target) {
        assertEquals(expected,BinaryResearch.binarySearch(expected,target));
    }
}