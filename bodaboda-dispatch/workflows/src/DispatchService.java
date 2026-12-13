package bodasystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Holds the people and trips in memory and creates them with generated IDs. */
public class DispatchService {
    private final List<Rider> riders = new ArrayList<>();
    private final List<BodaRider> bodaRiders = new ArrayList<>();
    private final List<Trip> trips = new ArrayList<>();

    public Rider addRider(String name, String phone, double openingBalance) {
        Rider r = new Rider(String.format("R%03d", riders.size() + 1), name, phone, openingBalance);
        riders.add(r);
        return r;
    }

    public BodaRider addBodaRider(String name, String phone, String plateNo) {
        BodaRider b = new BodaRider(String.format("B%03d", bodaRiders.size() + 1), name, phone, plateNo);
        for (BodaRider other : bodaRiders) {
            if (other.getPlateNo().equals(b.getPlateNo())) {
                throw new IllegalArgumentException("Plate " + b.getPlateNo() + " is already registered");
            }
        }
        bodaRiders.add(b);
        return b;
    }

    public Trip requestTrip(Rider rider, double km, FareCalculator calculator) {
        Trip t = new Trip(String.format("T%03d", trips.size() + 1), rider, km, calculator);
        trips.add(t);
        return t;
    }

    public List<BodaRider> availableBodaRiders() {
        List<BodaRider> out = new ArrayList<>();
        for (BodaRider b : bodaRiders) {
            if (b.isAvailable()) {
                out.add(b);
            }
        }
        return out;
    }

    public List<Rider> getRiders() {
        return Collections.unmodifiableList(riders);
    }

    public List<BodaRider> getBodaRiders() {
        return Collections.unmodifiableList(bodaRiders);
    }

    public List<Trip> getTrips() {
        return Collections.unmodifiableList(trips);
    }

    /** Adds a small set of example data for demos. */
    public void loadSampleData() {
        addRider("Aisha Namukasa", "0701234567", 30000);
        addRider("Brian Okello", "0772345678", 4000);
        addBodaRider("Moses Kato", "0753456789", "UEB 123K");
        addBodaRider("Peter Ssemwogerere", "0784567890", "UFA 456M");
    }
}

