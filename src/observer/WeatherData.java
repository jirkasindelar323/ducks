package observer;

import java.util.ArrayList;
import java.util.List;

public class WeatherData implements Subject{
    private float temp;
    private float humidity;
    private float pressure;
    private final List<Observer> observers;

    public WeatherData(){
        observers = new ArrayList<>();
    }

    public void registerObserver(Observer o) {
        observers.add(o);
    }

    public void removeObserver(Observer o) {
        int i = observers.indexOf(o);
        if(i>=0){
            observers.remove(i);
        }

    }

    public void notifyObservers() {
        for(Observer o: observers){
            o.update(temp, humidity, pressure);
        }
    }

    public void measurementsChanged() {
        notifyObservers();
    }

    public void setMeasurements(float temperature, float humidity, float pressure) {
        this.temp = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        measurementsChanged();
    }


}
