
package weatherstation;

import java.util.Locale;

public class CurrentConditionsDisplay implements WeatherObserver {

    @Override
    public void update(double temperature,
                       double humidity,
                       double pressure) {
        display(temperature, humidity, pressure);
    }

    public void display(double temperature,
                        double humidity,
                        double pressure) {

        System.out.println("Current conditions:");

        System.out.printf(Locale.US,
                "Temperature: %.1f °C%n", temperature);

        System.out.printf(Locale.US,
                "Humidity: %.1f %%%n", humidity);

        System.out.printf(Locale.US,
                "Pressure: %.1f hPa%n", pressure);
    }
}
