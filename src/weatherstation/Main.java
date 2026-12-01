
package weatherstation;

import java.util.Locale;

public class Main {

    public static void main(String[] args)
            throws InterruptedException {

        // Create the weather station
        WeatherStation station = new WeatherStation();

        // Create observers
        CurrentConditionsDisplay display =
                new CurrentConditionsDisplay();

        TemperatureAlert alert =
                new TemperatureAlert();

        // Subscribe both observers
        station.subscribe(display);
        station.subscribe(alert);

        // First measurement
        System.out.println("--- First measurement ---");

        station.setMeasurements(24.5, 65.0, 1013.2);

        // Second measurement
        System.out.println("\n--- Second measurement ---");

        station.setMeasurements(32.4, 52.0, 1008.7);

        // Unsubscribe the display
        station.unsubscribe(display);

        // Third measurement
        System.out.println("\n--- Third measurement ---");

        station.setMeasurements(35.2, 48.0, 1005.3);

        // Subscribe the display again for automatic updates
        station.subscribe(display);

        // Automatic weather data generation
        WeatherDataGenerator generator =
                new WeatherDataGenerator();

        System.out.println("\n--- Automatic weather updates ---");

        while (true) {

            double[] values = generator.getValues();

            station.setMeasurements(
                    values[0],
                    values[1],
                    values[2]
            );

            Thread.sleep(1000);
        }
    }
}
