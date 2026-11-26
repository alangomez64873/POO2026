package Talleres.Taller03.domain;

public class Bus extends TransportService {
    private double farePerPassenger;
    private int passengers;

    public Bus(String id, int passengers, double farePerPassenger) {
        super(id);
        setPassengers(passengers);
        setFarePerPassenger(farePerPassenger);
    }

    public double getFarePerPassenger() {
        return farePerPassenger;
    }

    public void setFarePerPassenger(double farePerPassenger) {
        if (farePerPassenger < 0) {
            throw new IllegalArgumentException("Fare per passenger cannot be negative.");
        }
        this.farePerPassenger = farePerPassenger;
    }

    public int getPassengers() {
        return passengers;
    }

    public void setPassengers(int passengers) {
        if (passengers < 0) {
            throw new IllegalArgumentException("Passengers count cannot be negative.");
        }
        this.passengers = passengers;
    }

    @Override
    public double calculateFare() {
        return getPassengers() * getFarePerPassenger();
    }
}
