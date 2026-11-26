package Talleres.Taller03.domain;

public class Airplane extends TransportService {
    private double baseFare;
    private double pricePerKg;
    private double luggageKg;

    public Airplane(String id, double baseFare, double pricePerKg, double luggageKg) {
        super(id);
        setBaseFare(baseFare);
        setPricePerKg(pricePerKg);
        setLuggageKg(luggageKg);
    }

    public double getBaseFare() {
        return baseFare;
    }

    public void setBaseFare(double baseFare) {
        if (baseFare < 0) {
            throw new IllegalArgumentException("Base fare cannot be negative.");
        }
        this.baseFare = baseFare;
    }

    public double getPricePerKg() {
        return pricePerKg;
    }

    public void setPricePerKg(double pricePerKg) {
        if (pricePerKg < 0) {
            throw new IllegalArgumentException("Price per Kg cannot be negative.");
        }
        this.pricePerKg = pricePerKg;
    }

    public double getLuggageKg() {
        return luggageKg;
    }

    public void setLuggageKg(double luggageKg) {
        if (luggageKg < 0) {
            throw new IllegalArgumentException("Luggage weight cannot be negative.");
        }
        this.luggageKg = luggageKg;
    }

    @Override
    public double calculateFare() {
        return getBaseFare() + (getLuggageKg() * getPricePerKg());
    }
}
