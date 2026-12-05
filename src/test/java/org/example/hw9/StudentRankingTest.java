package org.example.hw9;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;


import java.util.List;
import java.util.stream.Stream;
import org.example.hw9.StudentRanking.Student;
import static org.junit.jupiter.api.Assertions.*;

class StudentRankingTest {

    static Stream<Arguments> rank() {
        return Stream.of(
                Arguments.arguments(
                        List.of(new Student("Ion", 8), new Student("Zendaya", 8),
                                new Student("Ana", 9), new Student("Bob", 8)),
                        List.of(new Student("Ana", 9), new Student("Bob", 8),
                                new Student("Ion", 8), new Student("Zendaya", 8))),
                Arguments.arguments(List.of(), List.of())
        );
    }

    @ParameterizedTest
    @MethodSource("rank")
    void studentRanking(List<Student> input, List<Student> expected) {
        assertEquals(expected, StudentRanking.rank(input));
    }
}