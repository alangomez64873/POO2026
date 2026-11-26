package Talleres.Taller03.domain;

public abstract class TransportService {
    private String id;

    public TransportService(String id) {
        setId(id);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID cannot be empty.");
        }
        this.id = id;
    }

    public abstract double calculateFare();
}

/*
 * taxi:
 * -tarifa base
 * -km recorrido
 * 
 * Bote: (hereda todo lo de taxi)
 * -tarifa base
 * -km recorrido
 * -cargo fijo de embarque
 * 
 * Bus:
 * -valor fijo por persona transportada
 * 
 * train:
 * -km recorrido
 * -cargo fijo servicio ferroviario
 * 
 * avion:
 * -tarifa base
 * - valor por kg
 */
