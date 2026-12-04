package waypoint.model;

public final class TicketAlreadyClosed extends IllegalStateException {
    public TicketAlreadyClosed(String message) {
        super(message);
    }
}
