
package org.example.hw8;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.params.provider.Arguments.arguments;

class BubbleSortTest {

    @ParameterizedTest(name = "{0} -> {1}")
    @MethodSource("arrays")
    void sort(int[] expected, int[] first) {
        BubbleSort.sort(first);
        assertArrayEquals(expected, first);
    }

    static Stream<Arguments> arrays() {
        return Stream.of(
                arguments(new int[]{1, 2, 3, 4, 5}, new int[]{5, 4, 3, 2, 1}),
                arguments(new int[]{1, 3, 3}, new int[]{3,3,1}),
                arguments(new int[]{-5, -2,0}, new int[]{-2,0,-5}),
                arguments(new int[]{1, 2, 3}, new int []{1,2,3}));

    }
}
