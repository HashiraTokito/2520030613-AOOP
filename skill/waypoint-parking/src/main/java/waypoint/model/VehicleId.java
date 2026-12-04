package waypoint.model;

/** Distinct vehicle identifier so IDs can never be swapped at a call site. */
public record VehicleId(String value) {
    public VehicleId {
        Ids.requireNonBlank(value, "vehicle id");
    }
}
