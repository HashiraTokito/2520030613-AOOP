package waypoint.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class RegistrationTest {
    @Test void normalisesAndAcceptsValidRegistrations() {
        Registration r1 = new Registration(" mh12ab1234 ");
        assertEquals("MH12AB1234", r1.value());

        Registration r2 = new Registration("dl01c9999");
        assertEquals("DL01C9999", r2.value());
    }

    @Test void rejectsNullOrMalformedRegistrations() {
        assertThrows(NullPointerException.class, () -> new Registration(null));
        assertThrows(IllegalArgumentException.class, () -> new Registration(""));
        assertThrows(IllegalArgumentException.class, () -> new Registration("MH12ABC1234"));
        assertThrows(IllegalArgumentException.class, () -> new Registration("M12AB1234"));
    }
}
