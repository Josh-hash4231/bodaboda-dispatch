package bodasystem;

/** Daytime pricing: 2000 + km x 1000 (UGX). */
public class NormalFare extends FareCalculator {
    @Override
    public double calcFare(double km) {
        requirePositiveDistance(km);
        return 2000 + km * 1000;
    }

    @Override
    public String getName() {
        return "Normal fare";
    }
}

