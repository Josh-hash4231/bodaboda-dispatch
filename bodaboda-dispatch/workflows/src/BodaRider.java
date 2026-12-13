
package bodasystem;

/** A motorcycle taxi driver. Deliberately NOT a Rider: drivers do not carry a passenger wallet. */
public class BodaRider extends User {
    private final String plateNo;
    private boolean available = true;

    public BodaRider(String id, String name, String phone, String plateNo) {
        super(id, name, phone);
        this.plateNo = requireText(plateNo, "Plate number").toUpperCase();
    }

    public String getPlateNo() {
        return plateNo;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String getRole() {
        return "BODA_RIDER";
    }
}
