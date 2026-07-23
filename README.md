# Traffic Radar System

A lightweight, rule-based traffic enforcement simulation written in Java. The system evaluates vehicle observations against a flexible rules engine to detect traffic violations (e.g., speeding, seatbelt non-compliance) and generate structured infraction reports, calculation of total fines in Egyptian Pounds (EGP).

## Project Structure

The project is organized into modular packages separating the domain models, validation rules, reporting, and execution logic:

```text
TrafficRadarSystem/
├── Main.java                # Application entry point & simulation bootstrap
├── Radar.java               # Engine that executes validation rules on observations
├── models/                  # Domain entity models
│   ├── VehicleObservation.java   # Snapshot of vehicle telemetry/state
│   ├── Fine.java                 # Representation of a penalty amount and reason
│   └── Violation.java            # Association of a vehicle plate with a Fine
├── rules/                   # Pluggable rule-set implementation
│   ├── Rule.java                 # Base interface for all traffic rules
│   ├── PrivateCarSpeedRule.java  # Speed limit check for private cars (>100 km/h)
│   ├── TruckSpeedRule.java       # Speed limit check for trucks (>80 km/h)
│   └── SeatbeltRule.java         # Driver seatbelt utilization check
└── reports/                 # Reporting and output generation
    └── ReportService.java        # Formats and prints traffic violation summaries
```

---

## Core Components

### 1. Data Models (`models/`)
* **[VehicleObservation.java](file:///d:/Private/Projects/TrafficRadarSystem/models/VehicleObservation.java)**: Represents the telemetry collected by a physical radar unit (License Plate, Type, Speed, Seatbelt usage).
* **[Fine.java](file:///d:/Private/Projects/TrafficRadarSystem/models/Fine.java)**: Stores details regarding a specific fine amount and explanation.
* **[Violation.java](file:///d:/Private/Projects/TrafficRadarSystem/models/Violation.java)**: Links a vehicle plate directly to a generated `Fine`.

### 2. Validation Rules (`rules/`)
* **[Rule.java](file:///d:/Private/Projects/TrafficRadarSystem/rules/Rule.java)**: An interface enforcing a single method `Fine evaluate(VehicleObservation obs)`.
* **[PrivateCarSpeedRule.java](file:///d:/Private/Projects/TrafficRadarSystem/rules/PrivateCarSpeedRule.java)**: Triggers a **300 EGP** fine if a private car is observed going over 100 km/h.
* **[TruckSpeedRule.java](file:///d:/Private/Projects/TrafficRadarSystem/rules/TruckSpeedRule.java)**: Triggers a **200 EGP** fine if a truck is observed going over 80 km/h.
* **[SeatbeltRule.java](file:///d:/Private/Projects/TrafficRadarSystem/rules/SeatbeltRule.java)**: Triggers a **100 EGP** fine if driver is observed without a seatbelt.

### 3. Execution & Reporting
* **[Radar.java](file:///d:/Private/Projects/TrafficRadarSystem/Radar.java)**: Serves as the central evaluation registry. Rules are registered into the engine via `addRule(Rule)`, and observations are inspected iteratively.
* **[ReportService.java](file:///d:/Private/Projects/TrafficRadarSystem/reports/ReportService.java)**: Prints violation summaries to the console, calculating the cumulative fine amount for each plate.

---

## Build & Execution

### Prerequisites
* Java SE Development Kit (JDK) 8 or higher.

### Compiling the Project
To compile all packages and the main class, run the following command in your terminal from the root directory:

```bash
javac Main.java Radar.java models/*.java rules/*.java reports/*.java
```

### Running the Program
After successful compilation, execute the simulation using:

```bash
java Main
```

---

## Sample Simulation Output

When you run the default configuration defined in `Main.java`, it processes three mock vehicle observations. You will see output similar to the following:

```text
Traffic for car ABC1234
Total amount: 300.0 EGP
Violations:
- speed of 101 exceeded max allowed 80 : 300 EGP

Traffic for car XYZ9876
Total amount: 300.0 EGP
Violations:
- Truck Speed Limit Exceeded (90.0 km/h) : 200 EGP
- Seatbelt not fastned : 100 EGP

Traffic for car MEOW555
Total amount: 100.0 EGP
Violations:
- Seatbelt not fastned : 100 EGP
```
