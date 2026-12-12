package util;

public final class Validator {

    private Validator() {
    }

    public static void requireNotBlank(
            String value, String fieldName) {

        if(value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " cannot be blank");
        }
    }

    public static void requirePositive(
            int value, String fieldName) {

        if(value <= 0) {
            throw new IllegalArgumentException(fieldName + " must be positive");
        }
    }

    public static void requireInRange(
            int value, int min, int max, String fieldName) {
        if (min > max) {
            throw new IllegalArgumentException(
                    "Minimum cannot be greater than maximum"
            );
        }

        if(value < min || value > max) {
            throw new IllegalArgumentException(fieldName + " must be between " + min + " and " + max);
        }
    }
}
