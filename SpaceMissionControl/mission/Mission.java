package mission;

import spacecraft.Spacecraft;

/**
 * Represents a single mission with a unique ID, spacecraft, and status.
 */
public class Mission {

    private static int counter = 1; // Static counter for unique IDs

    private final int missionId;
    private final Spacecraft spacecraft;
    private String status; // Scheduled, Launched, Failed

    public Mission(Spacecraft spacecraft) {
        if (spacecraft == null) {
            throw new IllegalArgumentException("Spacecraft cannot be null.");
        }
        this.spacecraft = spacecraft;
        this.missionId = counter++;
        this.status = "Scheduled";
    }

    public int getMissionId() {
        return missionId;
    }

    public Spacecraft getSpacecraft() {
        return spacecraft;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status == null || status.isEmpty()) {
            throw new IllegalArgumentException("Status cannot be null or empty.");
        }
        this.status = status;
    }

    @Override
    public String toString() {
        return "Mission ID: " + missionId + ", Spacecraft: " + spacecraft.getSpecs() + ", Status: " + status;
    }
}
