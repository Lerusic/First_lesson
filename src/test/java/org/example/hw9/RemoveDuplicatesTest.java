package org.example.hw9;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

import static java.util.stream.Collectors.toList;
import static org.junit.jupiter.api.Assertions.*;

class RemoveDuplicatesTest {

    @ParameterizedTest(name = "{0} ->{1}")
    @CsvSource({
            "3, 1, 2, 3, 1, 3, 2, 1",
            "2,2, 2, 2",
            "5,5",
            "\" \",\" \" "
    })
    void removeDuplicates(List<Integer> expected, List <Integer> duplicate) {
//        assertEquals(toList(expected),RemoveDuplicates.removeDuplicates(duplicate));
    }
}