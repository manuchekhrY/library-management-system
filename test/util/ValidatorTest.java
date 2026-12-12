package util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class ValidatorTest {

    @ParameterizedTest
    @ValueSource(ints = {-100, -5, -1, 0})
    void shouldRejectNonPositiveNumbers(int value) {

        assertThrows(IllegalArgumentException.class,
                () -> Validator.requirePositive(value, "ID"));
    }

    @ParameterizedTest
    @ValueSource(ints = {10, 5, 1, 12})
    void shouldAcceptPositiveNumber(int value) {
        assertDoesNotThrow(() -> Validator.requirePositive(value, "ID"));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   ", "\t", "\n"})
    void shouldRejectInvalidStrings(String value) {

        assertThrows(IllegalArgumentException.class,
                () -> Validator.requireNotBlank(value, "Title"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"Java", "Python", "Spring Boot"})
    void shouldAcceptValidStrings(String value) {

        assertDoesNotThrow(
                () -> Validator.requireNotBlank(value, "Title"));
    }

    @ParameterizedTest
    @CsvSource({
            "1, 1, 100",
            "50, 1, 100",
            "100, 1, 100"
    })
    void shouldAcceptValuesWithinRange(int value, int min, int max) {

        assertDoesNotThrow(
                () -> Validator.requireInRange(value, min, max, "Year"));
    }

    @ParameterizedTest
    @CsvSource({
            "0, 1, 100",
            "101, 1 ,100",
    })
    void shouldRejectValuesOutsideRange(int value, int min, int max) {
        assertThrows(IllegalArgumentException.class,
                () -> Validator.requireInRange(value, min, max, "Year"));
    }

    @Test
    void shouldRejectInvalidBoundaries() {

        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class,
                        () -> Validator.requireInRange(
                                10, 100, 1, "Publication year"));

        assertEquals("Minimum cannot be greater than maximum",
                exception.getMessage());
    }

    @ParameterizedTest
    @CsvSource({
            "ID, ID must be positive",
            "Issue number, Issue number must be positive"
    })
    void shouldProvideCorrectExceptionMessage(String fieldName, String expectedMessage) {

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> Validator.requirePositive(0, fieldName));

        assertEquals(expectedMessage, exception.getMessage());
    }

}