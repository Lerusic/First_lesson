package org.example.hw8;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class BinaryResearchTest {

    static Stream<Arguments> binaryresearch() {
        return Stream.of(
                Arguments.arguments(new int[]{1, 3, 5, 7, 9}, 1, 0),
                Arguments.arguments(new int[]{1, 3, 5, 7, 9}, 9, 4),
                Arguments.arguments(new int[]{1, 3, 5, 7, 9}, 5, 2),
                Arguments.arguments(new int[]{1, 3, 5, 7, 9}, 4, -1),
                Arguments.arguments(new int[]{1, 3, 5, 7, 9}, 0, -1),
                Arguments.arguments(new int[]{1, 3, 5, 7, 9}, 10, -1),
                Arguments.arguments(new int[]{5}, 5, 0),
                Arguments.arguments(new int[]{}, 5, -1)
        );
    }

    @ParameterizedTest(name = "target {1} in [{0}] -> {2}")
    @MethodSource("binaryresearch")
    void binarySearch(int[] array, int target, int expected) {
        assertEquals(expected, BinaryResearch.binarySearch(array, target));
    }
}