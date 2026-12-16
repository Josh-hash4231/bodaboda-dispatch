package bodasystem;

/** Night pricing: 3000 + km x 1500 (UGX). */
public class NightFare extends FareCalculator {
    @Override
    public double calcFare(double km) {
        requirePositiveDistance(km);
        return 3000 + km * 1500;
    }

    @Override
    public String getName() {
        return "Night fare";
    }
}

