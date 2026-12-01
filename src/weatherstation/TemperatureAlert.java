
package weatherstation;

import java.util.Locale;

public class TemperatureAlert implements WeatherObserver {

    @Override
    public void update(double temperature,
                       double humidity,
                       double pressure) {
        checkTemperature(temperature);
    }

    public void checkTemperature(double temperature) {

        if (temperature > 30) {
            System.out.printf(Locale.US,
                    "WARNING: High temperature: %.1f °C%n",
                    temperature);
        }
    }
}
