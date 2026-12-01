# Weather Station – Observer Design Pattern

## Project Overview

This project implements the Observer Design Pattern in Java through a Weather Station simulation.

The application receives temperature, humidity and atmospheric pressure measurements and automatically notifies all subscribed observers whenever new measurements become available.

## Features

- Subscribe and unsubscribe observers.
- Automatically notify registered observers.
- Display current weather conditions.
- Generate high-temperature alerts when temperature exceeds 30°C.
- Generate automatic weather measurements every second.
- Support multiple observers through a common interface.

## Technologies

- Java 23
- IntelliJ IDEA
- Observer Design Pattern

## Project Structure

- `WeatherObserver.java` – Observer interface.
- `WeatherStation.java` – Manages measurements and observers.
- `CurrentConditionsDisplay.java` – Displays current weather conditions.
- `TemperatureAlert.java` – Checks for high temperatures.
- `WeatherDataGenerator.java` – Generates automatic weather measurements.
- `Main.java` – Runs and tests the application.

## How to Run

1. Open the project in IntelliJ IDEA.
2. Open `Main.java`.
3. Run the `main()` method.
4. Observe the weather updates and temperature alerts in the console.
5. Stop the program manually to terminate automatic updates.

## Documentation

The `documentation` folder contains the UML class diagram and explanations of the Observer Pattern implementation.

## Design Pattern

The project uses the Observer Design Pattern to achieve loose coupling between the WeatherStation and its observers.
