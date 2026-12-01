package org.example.hw9;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toList;
import static org.junit.jupiter.api.Assertions.*;

class RemoveDuplicatesTest {


    static Stream<Arguments> remove(){
        return Stream.of
                (Arguments.arguments(List.of(3,1,3,2,1), List.of(3,1,2)),
                Arguments.arguments(List.of(2,4,5,3,5,2), List.of(2,4,5,3)));
    }

    @ParameterizedTest(name = "{0} ->{1}")
    @MethodSource("remove")

    void removeDuplicates(List<Integer> input, List<Integer> expected) {
        assertEquals(expected,RemoveDuplicates.removeDuplicates(input));
    }
}