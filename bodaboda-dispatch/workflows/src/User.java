package bodasystem;

/**
 * Base class for everyone who takes part in the system.
 * Holds the shared identity and contact rules so subclasses never repeat them.
 */
public abstract class User {
    private final String id;
    private String name;
    private String phone;

    protected User(String id, String name, String phone) {
        this.id = requireText(id, "ID");
        setName(name);
        setPhone(phone);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = requireText(name, "Name");
    }

    public String getPhone() {
        return phone;
    }

    /** Accepts digits with optional +, spaces or dashes; at least 10 digits. */
    public void setPhone(String phone) {
        if (phone == null) {
            throw new IllegalArgumentException("Phone number is required");
        }
        String cleaned = phone.replaceAll("[\\s-]", "");
        if (!cleaned.matches("\\+?\\d{10,15}")) {
            throw new IllegalArgumentException(
                    "Phone number must have 10 to 15 digits (for example 0700123456 or +256700123456)");
        }
        this.phone = cleaned;
    }

    /** Role label shown in the interface, implemented by each concrete user. */
    public abstract String getRole();

    protected static String requireText(String value, String label) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(label + " must not be blank");
        }
        return value.trim();
    }

    @Override
    public String toString() {
        return getRole() + " " + id + " (" + name + ")";
    }
}
