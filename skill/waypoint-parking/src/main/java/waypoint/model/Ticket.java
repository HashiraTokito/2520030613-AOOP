package waypoint.model;

import java.time.Instant;
import java.util.Objects;

/** ENTITY. Invariants:
 *   I1  entry is always present
 *   I2  exit is null, or not before entry
 *   I3  fare is null, or not negative
 *   I4  fare exists only if exit exists
 *   I5  a closed ticket never reopens
 */
public final class Ticket {
    private final TicketId id;
    private final SpotId spot;
    private final Instant entry;
    private Instant exit;
    private Money fare;

    private Ticket(TicketId id, SpotId spot, Instant entry) {
        this.id = Objects.requireNonNull(id, "ticket id must not be null");
        this.spot = Objects.requireNonNull(spot, "spot id must not be null");
        this.entry = Objects.requireNonNull(entry, "entry time must not be null");
    }

    public static Ticket open(TicketId id, SpotId spot, Instant entry) {
        return new Ticket(id, spot, entry);
    }

    public TicketId id() {
        return id;
    }

    public SpotId spot() {
        return spot;
    }

    public Instant entry() {
        return entry;
    }

    public Instant exit() {
        return exit;
    }

    public Money fare() {
        return fare;
    }

    public boolean isOpen() {
        return exit == null;
    }

    public Money close(Instant at, FarePolicy policy) {
        if (!isOpen()) {
            throw new TicketAlreadyClosed("Ticket " + id.value() + " is already closed");
        }
        Objects.requireNonNull(at, "exit time must not be null");
        Objects.requireNonNull(policy, "fare policy must not be null");
        if (at.isBefore(entry)) {
            throw new IllegalArgumentException("Exit time cannot be before entry time");
        }

        Money computedFare = Objects.requireNonNull(
            policy.fareFor(entry, at, spot),
            "computed fare must not be null"
        );
        if (computedFare.isNegative()) {
            throw new IllegalArgumentException("Fare cannot be negative: " + computedFare);
        }

        this.exit = at;
        this.fare = computedFare;
        return this.fare;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Ticket that)) return false;
        return this.id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return "Ticket[" + id.value() + ", spot=" + spot.value() + ", open=" + isOpen()
            + (fare != null ? ", fare=" + fare : "") + "]";
    }
}
