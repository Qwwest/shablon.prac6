public class TrainStrategy implements ICostCalculationStrategy {

    @Override
    public double calculateCost(TravelRequest request) {
        double baseRate = 0.2;
        double cost = request.getDistanceKm() * baseRate;

        if (request.getServiceClass().equals("Business")) {
            cost *= 1.4;
        }

        cost *= request.getPassengers();

        return cost;
    }
}