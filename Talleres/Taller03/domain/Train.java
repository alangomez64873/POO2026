package Talleres.Taller03.domain;

public class Train extends TransportService {
    private double pricePerKm;
    private double km;
    private double fixedCharge;

    public Train(String id, double pricePerKm, double fixedCharge) {
        super(id);
        setPricePerKm(pricePerKm);
        setFixedCharge(fixedCharge);
        this.km = 0; // Valor inicial por defecto si se establece después
    }

    public Train(String id, double pricePerKm, double km, double fixedCharge) {
        super(id);
        setPricePerKm(pricePerKm);
        setKm(km);
        setFixedCharge(fixedCharge);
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

    public double getFixedCharge() {
        return fixedCharge;
    }

    public void setFixedCharge(double fixedCharge) {
        if (fixedCharge < 0) {
            throw new IllegalArgumentException("Fixed charge cannot be negative.");
        }
        this.fixedCharge = fixedCharge;
    }

    @Override
    public double calculateFare() {
        return (getKm() * getPricePerKm()) + getFixedCharge();
    }
}
