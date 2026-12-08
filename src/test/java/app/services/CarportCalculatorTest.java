package app.services;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CarportCalculatorTest {
    private final CarportCalculator calculator = new CarportCalculator();

    @ParameterizedTest
    @CsvSource({"240,330", "270,360", "300,390"})
    void calculatesPostLength(int height, int expected) {
        assertEquals(expected, calculator.calculatePostLength(height));
    }

    @ParameterizedTest
    @CsvSource({"240,240", "420,420", "600,600"})
    void calculatesRafterLength(int width, int expected) {
        assertEquals(expected, calculator.calculateRafterLength(width));
    }
}
