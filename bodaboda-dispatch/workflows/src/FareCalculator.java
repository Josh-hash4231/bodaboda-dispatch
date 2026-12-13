package bodasystem;

/** Strategy for pricing a trip. Subclasses supply the rate; validation is shared here. */
public abstract class FareCalculator {

    /** Fare in UGX for the given distance in kilometres. */
    public abstract double calcFare(double km);

    /** Short name shown in the interface. */
    public String getName() {
        return getClass().getSimpleName();
    }

    /** Shared guard so every fare type rejects bad distances the same way. */
    protected static void requirePositiveDistance(double km) {
        if (Double.isNaN(km) || Double.isInfinite(km) || km <= 0) {
            throw new IllegalArgumentException("Distance must be greater than zero");
        }
    }
}

