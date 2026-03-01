public class AirStrategy implements ICostCalculationStrategy {

    @Override
    public double calculateCost(TravelRequest request) {
        double baseRate = 0.5;
        double cost = request.getDistanceKm() * baseRate;

        if (request.getServiceClass().equals("Business")) {
            cost *= 1.8;
        }

        cost *= request.getPassengers();

        if (request.isChildDiscount()) {
            cost *= 0.9;
        }

        if (request.isSeniorDiscount()) {
            cost *= 0.85;
        }

        return cost;
    }
}