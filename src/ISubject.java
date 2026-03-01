public interface ISubject {
    void attach(String stock, IObserver observer);
    void detach(String stock, IObserver observer);
    void notifyObservers(String stock);
}