package spacecraft;

/**
 * Spacecraft interface defines common behaviors for all types of spacecraft.
 * This allows us to treat all spacecraft uniformly while maintaining extensibility.
 */
public interface Spacecraft {
    void launch();
    String getSpecs();
}
