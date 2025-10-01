package mission;

import spacecraft.Spacecraft;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Singleton Mission Control Center.
 * Manages all missions, supports scheduling, cancelling, and launching.
 */
public class MissionControlCenter {

    private static volatile MissionControlCenter instance;
    private final List<Mission> missions;

    private MissionControlCenter() {
        missions = new ArrayList<>();
    }

    public static MissionControlCenter getInstance() {
        if (instance == null) {
            synchronized (MissionControlCenter.class) {
                if (instance == null) {
                    instance = new MissionControlCenter();
                }
            }
        }
        return instance;
    }

    public Mission scheduleMission(Spacecraft spacecraft) {
        Mission mission = new Mission(spacecraft);
        missions.add(mission);
        System.out.println("Mission scheduled: " + mission);
        return mission;
    }

    public boolean cancelMission(int missionId) {
        Optional<Mission> missionOpt = missions.stream()
                .filter(m -> m.getMissionId() == missionId && m.getStatus().equals("Scheduled"))
                .findFirst();
        if (missionOpt.isPresent()) {
            missionOpt.get().setStatus("Cancelled");
            System.out.println("Mission cancelled: " + missionOpt.get());
            return true;
        } else {
            System.out.println("Mission not found or already launched.");
            return false;
        }
    }

    public void viewMissions() {
        System.out.println("\n--- All Missions ---");
        if (missions.isEmpty()) {
            System.out.println("No missions scheduled yet.");
        } else {
            for (Mission m : missions) {
                System.out.println(m);
            }
        }
    }

    public void launchAllMissions() {
        System.out.println("\n--- Launching All Scheduled Missions ---");
        for (Mission mission : missions) {
            if (mission.getStatus().equals("Scheduled")) {
                try {
                    mission.getSpacecraft().launch();
                    mission.setStatus("Launched");
                    // Simulate success/failure
                    if (Math.random() < 0.05) {
                        mission.setStatus("Failed");
                        System.out.println("Mission ID " + mission.getMissionId() + " FAILED!");
                    }
                } catch (Exception e) {
                    mission.setStatus("Failed");
                    System.out.println("Mission ID " + mission.getMissionId() + " FAILED: " + e.getMessage());
                }
            }
        }
        System.out.println("--- All Launch Attempts Completed ---\n");
    }
}
