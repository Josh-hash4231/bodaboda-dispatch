package bodasystem;

/**
 * One ride. Depends only on the abstract FareCalculator, so new fare types
 * (for example PeakFare or HolidayFare) need no change here.
 */
public class Trip {
    private static final double CENT = 0.005;

    private final String tripId;
    private final Rider rider;
    private final FareCalculator calculator;
    private final double km;
    private final double fare;
    private BodaRider bodaRider;
    private TripStatus status = TripStatus.REQUESTED;
    private boolean paid;

    public Trip(String tripId, Rider rider, double km, FareCalculator calculator) {
        if (tripId == null || tripId.trim().isEmpty()) {
            throw new IllegalArgumentException("Trip ID must not be blank");
        }
        if (rider == null) {
            throw new IllegalArgumentException("A trip needs a rider");
        }
        if (calculator == null) {
            throw new IllegalArgumentException("A trip needs a fare calculator");
        }
        this.tripId = tripId.trim();
        this.rider = rider;
        this.calculator = calculator;
        this.km = km;
        this.fare = calculator.calcFare(km); // polymorphic call, rejects bad distances
    }

    public void assignRider(BodaRider boda) {
        if (status != TripStatus.REQUESTED) {
            throw new IllegalStateException("Only a REQUESTED trip can be assigned (now " + status + ")");
        }
        if (boda == null) {
            throw new IllegalArgumentException("A boda rider is required");
        }
        if (!boda.isAvailable()) {
            throw new IllegalStateException(boda.getName() + " is not available");
        }
        boda.setAvailable(false);
        this.bodaRider = boda;
        this.status = TripStatus.ASSIGNED;
    }

    public void startTrip() {
        if (status != TripStatus.ASSIGNED) {
            throw new IllegalStateException("Only an ASSIGNED trip can start (now " + status + ")");
        }
        status = TripStatus.ONGOING;
    }

    /** Settles the exact fare from the rider's wallet and frees the boda rider. */
    public void completeTrip(double amount) {
        if (status != TripStatus.ONGOING) {
            throw new IllegalStateException("Only an ONGOING trip can be completed (now " + status + ")");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than zero");
        }
        if (amount > fare + CENT) {
            throw new IllegalArgumentException("Overpayment: the fare is " + Money.format(fare));
        }
        if (amount < fare - CENT) {
            throw new IllegalArgumentException("Underpayment: the fare is " + Money.format(fare));
        }
        rider.pay(fare); // may throw IllegalStateException if the wallet is too low
        paid = true;
        status = TripStatus.COMPLETED;
        bodaRider.setAvailable(true);
    }

    public String getTripId() {
        return tripId;
    }

    public Rider getRider() {
        return rider;
    }

    public BodaRider getBodaRider() {
        return bodaRider;
    }

    public double getKm() {
        return km;
    }

    public double getFare() {
        return fare;
    }

    public String getFareType() {
        return calculator.getName();
    }

    public TripStatus getStatus() {
        return status;
    }

    public boolean isPaid() {
        return paid;
    }
}

