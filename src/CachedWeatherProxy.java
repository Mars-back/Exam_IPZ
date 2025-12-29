class CachedWeatherProxy implements WeatherService
{
    private final RealWeatherService realService;
    private String cachedData;
    private long lastFetchTime;
    private static final long CACHE_DURATION_MS = 5000; // Кеш живе 5 секунд

    public CachedWeatherProxy()
    {
        this.realService = new RealWeatherService();
    }

    @Override
    public String getWeatherData()
    {
        long currentTime = System.currentTimeMillis();

        if (cachedData == null || (currentTime - lastFetchTime) > CACHE_DURATION_MS)
        {
            cachedData = realService.getWeatherData();
            lastFetchTime = currentTime;
            System.out.println("[Proxy] Кеш оновлено.");
        }
        else
        {
            System.out.println("[Proxy] Повернення даних з кешу.");
        }

        return cachedData;
    }
}