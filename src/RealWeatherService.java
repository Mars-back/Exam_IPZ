import java.util.Random;

class RealWeatherService implements WeatherService
{
    @Override
    public String getWeatherData()
    {
        System.out.println("[RealService] Звернення до зовнішнього API погоди...");
        int temp = -10 + new Random().nextInt(40);
        return "Температура: " + temp + "°C, Ясно";
    }
}
