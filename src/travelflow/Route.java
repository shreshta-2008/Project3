package travelflow;

public class Route {
    int routeId;
    String type;
    String source;
    String destination;
    double price;
    int duration;
    int seats;

    public Route(int routeId, String type, String source, String destination,
                 double price, int duration, int seats) {
        this.routeId = routeId;
        this.type = type;
        this.source = source;
        this.destination = destination;
        this.price = price;
        this.duration = duration;
        this.seats = seats;
    }

    public String toString() {
        return "RouteID: " + routeId +
                " | Type: " + type +
                " | " + source + " -> " + destination +
                " | Price: " + price +
                " | Duration: " + duration + " mins" +
                " | Seats: " + seats;
    }
}