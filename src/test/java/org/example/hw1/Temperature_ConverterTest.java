package org.example.hw1;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;


import static org.junit.jupiter.api.Assertions.*;

class Temperature_ConverterTest {

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource(
            {
                    "32.0,0",
                    "212.0,100",
                    "-40.0, -40",
                    "98.6,37",
                    "97.88,36.6",
                    "-459.67, -273.15",
                    "-461.2,-274"

     }
     )
    void temperatureConverter(BigDecimal expected, double celcius) {
        BigDecimal actual =  Temperature_Converter.temperatureConverter(celcius);
        assertEquals(0, expected.compareTo(actual));
    }
}