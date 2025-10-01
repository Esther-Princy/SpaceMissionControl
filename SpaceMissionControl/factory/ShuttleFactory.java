package factory;

import spacecraft.Shuttle;
import spacecraft.Spacecraft;

/**
 * Factory for creating Shuttle objects.
 */
public class ShuttleFactory implements SpacecraftFactory {

    private final String name;
    private final int crewCapacity;

    public ShuttleFactory(String name, int crewCapacity) {
        this.name = name;
        this.crewCapacity = crewCapacity;
    }

    @Override
    public Spacecraft createSpacecraft() {
        return new Shuttle(name, crewCapacity);
    }
}
