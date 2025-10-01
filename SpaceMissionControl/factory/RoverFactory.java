package factory;

import spacecraft.Rover;
import spacecraft.Spacecraft;

/**
 * Factory for creating Rover objects.
 */
public class RoverFactory implements SpacecraftFactory {

    private final String name;
    private final String planet;

    public RoverFactory(String name, String planet) {
        this.name = name;
        this.planet = planet;
    }

    @Override
    public Spacecraft createSpacecraft() {
        return new Rover(name, planet);
    }
}
