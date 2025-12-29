import java.util.ArrayList;
import java.util.List;

class WeatherStation implements Subject
{
    private List<Observer> observers = new ArrayList<>();
    private WeatherService weatherService;
    private String currentWeather;

    public WeatherStation(WeatherService service)
    {
        this.weatherService = service;
    }

    public void refreshWeather()
    {
        System.out.println("\n--- Запит на оновлення погоди ---");
        String newData = weatherService.getWeatherData();

        this.currentWeather = newData;
        notifyObservers();
    }

    @Override
    public void attach(Observer o)
    {
        observers.add(o);
    }

    @Override
    public void detach(Observer o)
    {
        observers.remove(o);
    }

    @Override
    public void notifyObservers()
    {
        for (Observer observer : observers)
        {
            observer.update(currentWeather);
        }
    }
}