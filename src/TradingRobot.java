public class TradingRobot implements IObserver {

    private double threshold;

    public TradingRobot(double threshold) {
        this.threshold = threshold;
    }

    @Override
    public void update(String stock, double price) {

        if (price > threshold) {
            System.out.println("Robot: SELL " + stock);
        } else {
            System.out.println("Robot: BUY " + stock);
        }
    }
}