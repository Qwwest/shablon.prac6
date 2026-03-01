public class TravelRequest {

    private double distanceKm;
    private int passengers;
    private String serviceClass; // "Economy" немесе "Business"
    private boolean childDiscount;
    private boolean seniorDiscount;

    public TravelRequest(double distanceKm, int passengers,
                         String serviceClass,
                         boolean childDiscount,
                         boolean seniorDiscount) {
        this.distanceKm = distanceKm;
        this.passengers = passengers;
        this.serviceClass = serviceClass;
        this.childDiscount = childDiscount;
        this.seniorDiscount = seniorDiscount;
    }

    public double getDistanceKm() { return distanceKm; }
    public int getPassengers() { return passengers; }
    public String getServiceClass() { return serviceClass; }
    public boolean isChildDiscount() { return childDiscount; }
    public boolean isSeniorDiscount() { return seniorDiscount; }
}