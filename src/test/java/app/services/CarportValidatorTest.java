package app.services;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CarportValidatorTest {
    private final CarportValidator validator = new CarportValidator();

    @ParameterizedTest
    @CsvSource({"420,true", "239,false", "240,true", "241,false", "270,true", "570,true", "599,false", "600,true", "601,false"})
    void validatesWidth(int width, boolean expected) {
        assertEquals(expected, validator.isValidWidth(width));
    }

    @ParameterizedTest
    @CsvSource({"480,true", "239,false", "240,true", "241,false", "779,false", "780,true", "781,false"})
    void validatesLength(int length, boolean expected) {
        assertEquals(expected, validator.isValidLength(length));
    }
}
