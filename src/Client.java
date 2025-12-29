class Client implements Observer
{
    private String name;

    public Client(String name)
    {
        this.name = name;
    }

    @Override
    public void update(String weatherInfo)
    {
        System.out.println(" > Клієнт " + name + " отримав оновлення: " + weatherInfo);
    }
}