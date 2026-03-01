public class Main {

    public static void main(String[] args) {

        TravelRequest request = new TravelRequest(
                1500,
                2,
                "Business",
                false,
                true
        );

        TravelBookingContext context = new TravelBookingContext();

        context.setStrategy(new AirStrategy());
        System.out.println("Air: " + context.calculate(request));

        context.setStrategy(new TrainStrategy());
        System.out.println("Train: " + context.calculate(request));

        context.setStrategy(new BusStrategy());
        System.out.println("Bus: " + context.calculate(request));

        System.out.println("----------");

        runObserverDemo();
    }

    public static void runObserverDemo() {
        StockExchange exchange = new StockExchange();

        Trader trader1 = new Trader("Alice");
        Trader trader2 = new Trader("Bob");
        TradingRobot robot = new TradingRobot(100);

        exchange.attach("AAPL", trader1);
        exchange.attach("AAPL", robot);
        exchange.attach("GOOG", trader2);

        exchange.setStockPrice("AAPL", 120);
        exchange.setStockPrice("AAPL", 80);
        exchange.setStockPrice("GOOG", 150);
    }
}