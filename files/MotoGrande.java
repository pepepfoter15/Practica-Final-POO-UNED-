/**
 * Clase que representa una moto de gran cilindrada del sistema de movilidad.
 * 
 * Hereda de {@code Moto} y tiene un consumo de batería de 0.25% por minuto.
 * Este tipo de moto tiene más autonomía, pero es más costosa de alquilar.
 * 
 * Implementa automáticamente las interfaces {@code Localizable},
 * {@code Reservable} y {@code Mantenible} gracias a la herencia de {@code Vehiculo}.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public class MotoGrande extends Moto {

    private final double consumo = 0.25;

    // ---------------- Constructor ----------------

    /**
     * Crea una nueva moto grande.
     * 
     * @param id Identificador único del vehículo.
     * @param bateria Porcentaje de batería inicial.
     * @param localizacion Coordenada inicial donde se encuentra la moto.
     */
    public MotoGrande(String id, double bateria, Coordenada localizacion) {
        super(id, bateria, localizacion, true);
    }

    /** Devuelve el consumo energético por minuto de uso. */
    public double getConsumo() {
        return consumo;
    }

    /**
     * Devuelve una representación textual de la moto grande,
     * incluyendo su consumo de batería.
     */
    @Override
    public String toString() {
        return super.toString() + ", Consumo: " + consumo + "%/min";
    }
}
