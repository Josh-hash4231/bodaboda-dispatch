package bodasystem;

/** A passenger who requests trips and pays from a wallet. */
public class Rider extends User {
    private double wallet;

    public Rider(String id, String name, String phone) {
        this(id, name, phone, 0);
    }

    public Rider(String id, String name, String phone, double openingBalance) {
        super(id, name, phone);
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance must not be negative");
        }
        this.wallet = openingBalance;
    }

    public double getWallet() {
        return wallet;
    }

    public void addMoney(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Top-up amount must be greater than zero");
        }
        wallet += amount;
    }

    public void pay(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than zero");
        }
        if (amount > wallet) {
            throw new IllegalStateException("Insufficient wallet funds: need "
                    + Money.format(amount) + " but wallet has " + Money.format(wallet));
        }
        wallet -= amount;
    }

    @Override
    public String getRole() {
        return "RIDER";
    }
}

