package spacecraft;

/**
 * Rover class implements Spacecraft interface.
 * Represents a robotic rover for planetary exploration.
 */
public class Rover implements Spacecraft {

    private final String name;
    private final String planet;

    public Rover(String name, String planet) {
        if(name == null || name.isEmpty() || planet == null || planet.isEmpty()) {
            throw new IllegalArgumentException("Name and planet must be provided for Rover.");
        }
        this.name = name;
        this.planet = planet;
    }

    @Override
    public void launch() {
        System.out.println("Launching Rover: " + name + " to explore " + planet);
    }

    @Override
    public String getSpecs() {
        return "Rover [Name=" + name + ", Planet=" + planet + "]";
    }
}
