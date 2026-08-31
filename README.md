# Mechanical Arm Simulator

A desktop application developed with **Java and JavaFX** that simulates a mechanical arm operating inside a 10×10 grid.

The arm can move horizontally and vertically, pick up colored cubes, and drop them in different positions. The application can be controlled using both **keyboard shortcuts** and **graphical buttons**.

## Features

* 10×10 interactive grid
* Mechanical arm simulation
* Colored cube stacks
* Move up, down, left, and right
* Pick up and drop cubes
* Keyboard and graphical controls
* Dynamic scene updates

## Controls

| Key             | Action         |
| --------------- | -------------- |
| `↑` `↓` `←` `→` | Move the arm   |
| `R`             | Pick up a cube |
| `SPACE`         | Drop a cube    |

The interface also provides buttons for movement, picking up, and dropping cubes.

## Technologies

* Java 22
* JavaFX
* Apache Ant
* NetBeans

## Project Structure

```text
Pry_Final/
└── src/
    └── pry_final/
        ├── Pry_Final.java
        ├── brazo.java
        ├── cubo.java
        └── escenario.java
```

### Main Components

* **`Pry_Final.java`** — Main application and event handling.
* **`brazo.java`** — Mechanical arm movement and cube interaction.
* **`cubo.java`** — Cube representation and properties.
* **`escenario.java`** — Grid, cube stacks, and graphical interface.

## Requirements

* JDK 22
* JavaFX
* NetBeans or another Java IDE with JavaFX support.

> **Note:** The original project contains a local JavaFX configuration path, so it may need to be updated according to your JavaFX installation.

## Setup

1. **Clone the repository**

```bash
https://github.com/iFelipex11/Mechanical-Arm-Simulator.git
cd Mechanical-Arm-Simulator
```

2. **Install JavaFX**

Download and install the JavaFX SDK compatible with **JDK 22**.

3. **Configure JavaFX**

Configure the JavaFX SDK in your IDE and make sure the following modules are available:

```text
javafx.controls
javafx.fxml
```

If necessary, update the JavaFX module path in the project configuration to point to the location of your JavaFX `lib` folder.

4. **Run the project**

Open the project in **NetBeans** and run the main class:

```text
pry_final.Pry_Final
```



The project was originally developed as an academic exercise focused on **object-oriented programming, data structures, graphical interfaces, and event-driven programming**.
