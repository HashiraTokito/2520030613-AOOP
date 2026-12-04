package waypoint.model;

/** Distinct ticket identifier so IDs can never be swapped at a call site. */
public record TicketId(String value) {
    public TicketId {
        Ids.requireNonBlank(value, "ticket id");
    }
}
