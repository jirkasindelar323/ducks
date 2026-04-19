package observer;

public class StatisticDisplay implements Observer, DisplayElement{
    private float avgTemp=0;
    private float avgHumidity=0;
    private float avgPressure=0;

    public void display() {
        IO.println("");
    }

    public void update(float temp, float humidity, float pressure) {

    }
}
