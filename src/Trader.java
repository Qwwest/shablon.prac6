public class Trader implements IObserver {

    private String name;

    public Trader(String name) {
        this.name = name;
    }

    @Override
    public void update(String stock, double price) {
        System.out.println(name + " notified: " + stock + " new price = " + price);
    }
}