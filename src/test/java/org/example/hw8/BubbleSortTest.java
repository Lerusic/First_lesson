package org.example.hw8;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class BubbleSortTest {

    @ParameterizedTest( name = "{0} -> {1}")
    @CsvSource({
            "'1,2,3,4,5','5,4,3,2,1'"
    })

    void sort(int [] expected ,int [] first) {
//        assertEquals(expected,BubbleSort.sort(first));
    }
}