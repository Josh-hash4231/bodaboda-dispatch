package bodasystem;

/** Small helper for showing UGX amounts consistently. */
public final class Money {
    private Money() {
    }

    public static String format(double amount) {
        return String.format("UGX %,.0f", amount);
    }
}

