package waypoint.model;

import java.util.Objects;

/** Shared validation for distinct ID types (TicketId, SpotId, VehicleId). */
public final class Ids {
    private Ids() {}

    public static String requireNonBlank(String value, String label) {
        Objects.requireNonNull(value, label + " must not be null");
        if (value.isBlank()) {
            throw new IllegalArgumentException(label + " must not be blank");
        }
        return value;
    }
}
