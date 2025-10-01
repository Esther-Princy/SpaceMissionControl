package factory;

import spacecraft.Satellite;
import spacecraft.Spacecraft;

/**
 * Factory for creating Satellite objects.
 */
public class SatelliteFactory implements SpacecraftFactory {

    private final String name;
    private final String purpose;

    public SatelliteFactory(String name, String purpose) {
        this.name = name;
        this.purpose = purpose;
    }

    @Override
    public Spacecraft createSpacecraft() {
        return new Satellite(name, purpose);
    }
}
