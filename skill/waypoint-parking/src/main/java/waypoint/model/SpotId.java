package waypoint.model;

/** Distinct spot identifier so IDs can never be swapped at a call site. */
public record SpotId(String value) {
    public SpotId {
        Ids.requireNonBlank(value, "spot id");
    }
}
