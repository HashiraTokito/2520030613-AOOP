package waypoint.model;

import java.util.*;

/** VALUE OBJECT. Exact money. */
public final class Money implements Comparable<Money> {
    public static final Currency INR = Currency.getInstance("INR");
    public static final Currency USD = Currency.getInstance("USD");

    private final long paise;
    private final Currency currency;

    private Money(long paise, Currency currency) {
        this.paise = paise;
        this.currency = Objects.requireNonNull(currency, "currency must not be null");
    }

    public static Money ofMinor(long minorUnits, Currency currency) {
        return new Money(minorUnits, currency);
    }

    public static Money rupees(long rupees) {
        return new Money(Math.multiplyExact(rupees, 100L), INR);
    }

    public long paise() {
        return paise;
    }

    public Currency currency() {
        return currency;
    }

    public Money plus(Money other) {
        requireSameCurrency(other);
        return new Money(Math.addExact(this.paise, other.paise), this.currency);
    }

    public Money minus(Money other) {
        requireSameCurrency(other);
        return new Money(Math.subtractExact(this.paise, other.paise), this.currency);
    }

    public Money times(int factor) {
        return new Money(Math.multiplyExact(this.paise, (long) factor), this.currency);
    }

    public boolean isNegative() {
        return this.paise < 0;
    }

    public List<Money> allocate(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Number of shares must be positive: " + n);
        }
        long base = this.paise / n;
        long remainder = this.paise % n;
        long step = Long.signum(remainder);
        long extraShares = Math.abs(remainder);

        List<Money> shares = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            long shareAmount = base + (i < extraShares ? step : 0L);
            shares.add(new Money(shareAmount, this.currency));
        }
        return List.copyOf(shares);
    }

    @Override
    public int compareTo(Money other) {
        requireSameCurrency(other);
        return Long.compare(this.paise, other.paise);
    }

    private void requireSameCurrency(Money other) {
        Objects.requireNonNull(other, "other money must not be null");
        if (!this.currency.equals(other.currency)) {
            throw new CurrencyMismatch(
                "Cannot combine " + this.currency.getCurrencyCode() + " and " + other.currency.getCurrencyCode()
            );
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Money that)) return false;
        return this.paise == that.paise && this.currency.equals(that.currency);
    }

    @Override
    public int hashCode() {
        return Objects.hash(paise, currency);
    }

    @Override
    public String toString() {
        int digits = Math.max(0, currency.getDefaultFractionDigits());
        if (digits == 0) {
            return currency.getCurrencyCode() + " " + paise;
        }
        long divisor = 1L;
        for (int i = 0; i < digits; i++) {
            divisor *= 10L;
        }
        long major = Math.abs(paise / divisor);
        long minor = Math.abs(paise % divisor);
        String sign = paise < 0 ? "-" : "";
        return sign + currency.getCurrencyCode() + " " + major + "." + String.format("%0" + digits + "d", minor);
    }
}
