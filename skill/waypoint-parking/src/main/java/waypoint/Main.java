package waypoint;

import java.time.Duration;
import java.time.Instant;
import waypoint.model.*;

/** Demo runner so you can also run the project directly in VS Code. */
public final class Main {
    public static void main(String[] args) {
        Registration reg = new Registration(" mh12ab1234 ");
        VehicleId vehicleId = new VehicleId(reg.value());
        Spot spot = new Spot(new SpotId("A-101"));

        System.out.println("Registered vehicle : " + reg.value());
        System.out.println("Initial spot state : " + spot);

        boolean assigned = spot.tryAssign(vehicleId);
        System.out.println("Assigned to spot   : " + assigned + " -> " + spot);

        Instant entry = Instant.parse("2026-03-01T10:00:00Z");
        Instant exit = Instant.parse("2026-03-01T12:30:00Z");

        Ticket ticket = Ticket.open(new TicketId("T-001"), spot.id(), entry);
        System.out.println("Opened ticket      : " + ticket);

        FarePolicy hourlyPolicy = (in, out, s) -> {
            long minutes = Duration.between(in, out).toMinutes();
            long hoursRoundedUp = Math.max(1L, (minutes + 59L) / 60L);
            return Money.rupees(40).times((int) hoursRoundedUp);
        };

        Money totalFare = ticket.close(exit, hourlyPolicy);
        spot.release(vehicleId);

        System.out.println("Closed ticket      : " + ticket + " | Total Fare = " + totalFare);
        System.out.println("Final spot state   : " + spot);
        System.out.println("Split fare 3 ways  : " + Money.rupees(100).allocate(3));
    }
}
