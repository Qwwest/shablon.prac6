public class BusStrategy implements ICostCalculationStrategy {

    @Override
    public double calculateCost(TravelRequest request) {
        double baseRate = 0.1;
        return request.getDistanceKm() * baseRate * request.getPassengers();
    }
}