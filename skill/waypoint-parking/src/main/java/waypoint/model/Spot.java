package waypoint.model;

import java.util.Objects;

/** ENTITY. Identity = id. Invariant: a spot cannot be assigned while occupied. */
public final class Spot {
    private final SpotId id;
    private VehicleId occupant;   // the ONLY mutable field

    public Spot(SpotId id) {
        this.id = Objects.requireNonNull(id, "spot id must not be null");
    }

    public SpotId id() {
        return id;
    }

    public VehicleId occupant() {
        return occupant;
    }

    public boolean tryAssign(VehicleId v) {
        Objects.requireNonNull(v, "vehicle id must not be null");
        if (!isFree()) {
            return false;
        }
        this.occupant = v;
        return true;
    }

    public void release(VehicleId v) {
        Objects.requireNonNull(v, "vehicle id must not be null");
        if (this.occupant == null) {
            return;
        }
        if (!this.occupant.equals(v)) {
            throw new IllegalArgumentException("Spot " + id.value() + " is occupied by another vehicle");
        }
        this.occupant = null;
    }

    public boolean isFree() {
        return this.occupant == null;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Spot that)) return false;
        return this.id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return "Spot[" + id.value() + ", " + (isFree() ? "FREE" : "OCCUPIED by " + occupant.value()) + "]";
    }
}
