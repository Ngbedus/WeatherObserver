
# Weather Station – Observer Design Pattern

**Exercise:** Weather Station
**Java Design Pattern:** Observer Pattern

---x

## 1. Participants of the Observer Design Pattern

### Subject – WeatherStation

The WeatherStation class acts as the Subject in the Observer Pattern. It maintains a list of registered observers and provides methods to subscribe and unsubscribe components.

Whenever new weather measurements are received through the setMeasurements() method, the WeatherStation stores the measurements and automatically notifies all registered observers.

### Observer – WeatherObserver

The WeatherObserver interface defines the common update() method that all observers must implement.

This interface establishes a common communication mechanism between the WeatherStation and its observers.

### Concrete Observers

**CurrentConditionsDisplay**

This class implements the WeatherObserver interface. Whenever it receives an update, it displays the current temperature, humidity and atmospheric pressure.

**TemperatureAlert**

This class also implements the WeatherObserver interface. It checks the received temperature and displays a warning whenever the temperature exceeds 30°C.

### Client – Main

The Main class creates the WeatherStation and the observer objects. It subscribes them to the station, introduces weather measurements, tests the unsubscribe functionality and starts automatic weather data generation.

---

## 2. Loose Coupling and Extensibility

The implementation achieves loose coupling by making the WeatherStation communicate with observers through the WeatherObserver interface rather than depending directly on concrete observer classes.

The WeatherStation does not need to know what each observer does with the received measurements. Each observer is responsible for implementing its own update() method and performing its specific action.

The design also supports extensibility. A new observer can be introduced by implementing the WeatherObserver interface and subscribing it to the WeatherStation.

This allows additional components to receive weather updates without modifying the existing WeatherStation class.

---

## 3. Testing and Results

The implementation was tested using the sequence specified in the assignment.

The first measurement (24.5°C) displayed the current weather conditions without generating a temperature warning.

The second measurement (32.4°C) displayed the weather conditions and generated a high-temperature warning.

The CurrentConditionsDisplay observer was then unsubscribed. When the third measurement (35.2°C) was introduced, only TemperatureAlert received the notification and displayed a warning.

Finally, both observers were subscribed again and the WeatherDataGenerator was used to generate automatic weather measurements every second.

The results confirmed that subscription, unsubscription, automatic notifications and temperature alerts worked as expected.

---

## 4. Conclusion

The Weather Station application successfully demonstrates the Observer Design Pattern in Java.

The implementation separates the weather station from the components that receive its measurements, achieving loose coupling and allowing new observers to be added without modifying the WeatherStation class.
