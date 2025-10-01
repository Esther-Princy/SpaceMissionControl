# Space Exploration Mission Control System

## Overview

This project simulates a **Space Exploration Mission Control System** designed to manage scheduling, tracking, and launching various types of spacecraft missions. It demonstrates the use of two key **creational design patterns** — the **Factory Method** and the **Singleton** — in a clean, extensible, and interactive Java application.

---

## Features

- **Factory Method Pattern**: Abstracts spacecraft creation (Satellite, Rover, Shuttle) via separate factory classes, enabling easy extension to new spacecraft types.
- **Singleton Pattern**: Ensures a single instance of the `MissionControlCenter` manages all missions, providing centralized control and coordination.
- **Mission Management**:
  - Schedule new missions with unique IDs.
  - View all scheduled missions and their statuses.
  - Cancel missions before launch.
  - Launch all scheduled missions with simulated success/failure outcomes.
- **Interactive Console UI**:
  - Menu-driven system accepting dynamic user input.
  - Robust input validation and exception handling.
  - Detailed launch logs and status updates.
- **Extensibility**:
  - Easily add new spacecraft types or mission commands with minimal changes.
  - Separation of concerns for clear, maintainable architecture.

---

## Project Structure
SpaceMissionControl/
├── spacecraft/ # Spacecraft classes and specs
│ ├── Spacecraft.java
│ ├── Satellite.java
│ ├── Rover.java
│ └── Shuttle.java
├── factory/ # Factory classes implementing Factory Method pattern
│ ├── SpacecraftFactory.java
│ ├── SatelliteFactory.java
│ ├── RoverFactory.java
│ └── ShuttleFactory.java
├── mission/ # Mission control and mission tracking
│ ├── Mission.java
│ └── MissionControlCenter.java
├── Main.java # Main interactive console program
└── README.md # Project documentation


---

## How to Run

### Prerequisites

- Java JDK 8 or above installed and configured on your system.
- Command line terminal (Windows CMD, PowerShell, macOS Terminal, or Linux shell).

### Steps

1. Open a terminal and navigate to the project root directory (`SpaceMissionControl`).

2. Compile all Java source files:

```bash
javac spacecraft/*.java factory/*.java mission/*.java Main.java
java Main


