package Talleres.Taller03.domain;

public class Taxi extends TransportService {
    private double baseFare;
    private double pricePerKm;
    private double km;

    public Taxi(String id, double baseFare, double pricePerKm, double km) {
        super(id);
        setBaseFare(baseFare);
        setPricePerKm(pricePerKm);
        setKm(km);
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

    public double getPricePerKm() {
        return pricePerKm;
    }

    public void setPricePerKm(double pricePerKm) {
        if (pricePerKm < 0) {
            throw new IllegalArgumentException("Price per Km cannot be negative.");
        }
        this.pricePerKm = pricePerKm;
    }

    public double getKm() {
        return km;
    }

    public void setKm(double km) {
        if (km < 0) {
            throw new IllegalArgumentException("Kilometers cannot be negative.");
        }
        this.km = km;
    }

    @Override
    public double calculateFare() {
        return getBaseFare() + (getKm() * getPricePerKm());
    }
}
