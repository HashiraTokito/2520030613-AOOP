package waypoint.model;

import java.util.Locale;
import java.util.Objects;
import java.util.regex.Pattern;

/** VALUE OBJECT. Validates and normalises Indian vehicle registration numbers. */
public record Registration(String value) {
    // Format: two letters, two digits, one or two letters, four digits. e.g. MH12AB1234
    private static final Pattern FORMAT = Pattern.compile("^[A-Z]{2}[0-9]{2}[A-Z]{1,2}[0-9]{4}$");

    public Registration {
        Objects.requireNonNull(value, "registration value must not be null");
        value = value.trim().toUpperCase(Locale.ROOT);
        if (!FORMAT.matcher(value).matches()) {
            throw new IllegalArgumentException("Invalid registration format: " + value);
        }
    }
}
