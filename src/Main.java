import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main
{
    public static void main(String[] args) throws InterruptedException
    {
        WeatherService weatherProxy = new CachedWeatherProxy();

        WeatherStation station = new WeatherStation(weatherProxy);

        Client phoneApp = new Client("Мобільний додаток");
        Client websiteWidget = new Client("Віджет на сайті");

        station.attach(phoneApp);
        station.attach(websiteWidget);

        station.refreshWeather();

        Thread.sleep(2000);
        station.refreshWeather();

        Thread.sleep(4000);
        station.refreshWeather();
    }
}