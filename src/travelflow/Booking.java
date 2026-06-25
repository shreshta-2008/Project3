package travelflow;

public class Booking {
    int bookingId;
    int routeId;
    String passengerName;
    int seatsBooked;
    String status;

    public Booking(int bookingId, int routeId, String passengerName, int seatsBooked) {
        this.bookingId = bookingId;
        this.routeId = routeId;
        this.passengerName = passengerName;
        this.seatsBooked = seatsBooked;
        this.status = "CONFIRMED";
    }

    public String toString() {
        return "BookingID: " + bookingId +
                " | RouteID: " + routeId +
                " | Passenger: " + passengerName +
                " | Seats: " + seatsBooked +
                " | Status: " + status;
    }
}