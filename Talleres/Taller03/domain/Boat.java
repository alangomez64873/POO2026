package Talleres.Taller03.domain;

public class Boat extends Taxi {
    private double boardingFee;

    public Boat(String id, double baseFare, double pricePerKm, double km, double boardingFee) {
        super(id, baseFare, pricePerKm, km);
        setBoardingFee(boardingFee);
    }

    public double getBoardingFee() {
        return boardingFee;
    }

    public void setBoardingFee(double boardingFee) {
        if (boardingFee < 0) {
            throw new IllegalArgumentException("Boarding fee cannot be negative.");
        }
        this.boardingFee = boardingFee;
    }

    @Override
    public double calculateFare() {
        // Aprovecha la tarifa calculada por Taxi (base + km*precio) y le suma el cargo
        // de embarque
        return super.calculateFare() + getBoardingFee();
    }
}