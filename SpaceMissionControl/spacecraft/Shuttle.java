package spacecraft;

/**
 * Shuttle class implements Spacecraft interface.
 * Represents a crewed shuttle for human missions.
 */
public class Shuttle implements Spacecraft {

    private final String name;
    private final int crewCapacity;

    public Shuttle(String name, int crewCapacity) {
        if(name == null || name.isEmpty() || crewCapacity <= 0) {
            throw new IllegalArgumentException("Name must be provided and crewCapacity must be positive for Shuttle.");
        }
        this.name = name;
        this.crewCapacity = crewCapacity;
    }

    @Override
    public void launch() {
        System.out.println("Launching Shuttle: " + name + " with " + crewCapacity + " crew members");
    }

    @Override
    public String getSpecs() {
        return "Shuttle [Name=" + name + ", CrewCapacity=" + crewCapacity + "]";
    }
}
