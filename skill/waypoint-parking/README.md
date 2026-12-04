# Waypoint Parking — Domain Model

Domain-driven object-oriented design in Java 21 featuring immutable **Value Objects**, invariant-preserving **Entities**, and **JUnit 5** unit tests.

## Package Structure (`waypoint.model`)

### Value Objects
- **`Money`** — Exact integer-based currency arithmetic (`long` minor units + `Currency`, zero floating-point error, exact `allocate(int n)` distribution).
- **`Registration`** — Normalised and validated Indian vehicle registration numbers (e.g., `MH12AB1234`).
- **`TicketId`**, **`SpotId`**, **`VehicleId`** — Type-safe distinct identifiers rejecting `null` and blank values.

### Entities & Policies
- **`Spot`** — Parking spot entity with identity equality (`SpotId`), atomic `tryAssign`, and idempotent `release`.
- **`Ticket`** — Parking session entity enforcing entry/exit chronology, single-close lifecycle (`TicketAlreadyClosed`), non-negative fare invariants, and zero setter methods.
- **`FarePolicy`** — `@FunctionalInterface` strategy for calculating fares on ticket closure.

## Running in VS Code
1. Open this `waypoint-parking` folder in VS Code (with **Extension Pack for Java** installed).
2. **Run Demo:** Open `src/main/java/waypoint/Main.java` and click **Run**.
3. **Run Tests:** Open the **Testing** sidebar (beaker icon) or open `MoneyTest.java`, `TicketTest.java`, `SpotTest.java`, and `RegistrationTest.java` and click **Run Test**.
