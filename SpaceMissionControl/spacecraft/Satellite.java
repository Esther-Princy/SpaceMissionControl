package spacecraft;

/**
 * Satellite class implements Spacecraft interface.
 * Represents an unmanned orbiting satellite.
 */
public class Satellite implements Spacecraft {

    private final String name;
    private final String purpose;

    public Satellite(String name, String purpose) {
        if(name == null || name.isEmpty() || purpose == null || purpose.isEmpty()) {
            throw new IllegalArgumentException("Name and purpose must be provided for Satellite.");
        }
        this.name = name;
        this.purpose = purpose;
    }

    @Override
    public void launch() {
        System.out.println("Launching Satellite: " + name + " for " + purpose);
    }

    @Override
    public String getSpecs() {
        return "Satellite [Name=" + name + ", Purpose=" + purpose + "]";
    }
}
