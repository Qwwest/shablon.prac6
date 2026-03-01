import java.util.*;

public class StockExchange implements ISubject {

    private Map<String, List<IObserver>> observers = new HashMap<>();
    private Map<String, Double> stocks = new HashMap<>();

    public void setStockPrice(String stock, double price) {
        stocks.put(stock, price);
        notifyObservers(stock);
    }

    @Override
    public void attach(String stock, IObserver observer) {
        observers.computeIfAbsent(stock, k -> new ArrayList<>()).add(observer);
    }

    @Override
    public void detach(String stock, IObserver observer) {
        if (observers.containsKey(stock)) {
            observers.get(stock).remove(observer);
        }
    }

    @Override
    public void notifyObservers(String stock) {
        if (!observers.containsKey(stock)) return;

        double price = stocks.get(stock);

        for (IObserver observer : observers.get(stock)) {
            observer.update(stock, price);
        }
    }
}