package factory;

import spacecraft.Spacecraft;

/**
 * Factory interface for creating spacecraft.
 * Allows us to abstract spacecraft creation and support extensibility.
 */
public interface SpacecraftFactory {
    Spacecraft createSpacecraft();
}
