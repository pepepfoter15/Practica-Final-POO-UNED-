/**
 * Clase que representa una moto de pequeña cilindrada del sistema de movilidad.
 * 
 * Hereda de {@code Moto} y tiene un consumo de batería de 0.4% por minuto.
 * Este tipo de moto es más económica para alquilar, pero se agota más rápidamente.
 * 
 * Implementa automáticamente las interfaces {@code Localizable},
 * {@code Reservable} y {@code Mantenible} a través de la clase {@code Vehiculo}.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public class MotoPequeña extends Moto {

    private final double consumo = 0.4;

    // ---------------- Constructor ----------------

    /**
     * Crea una nueva moto pequeña.
     * 
     * @param id Identificador único del vehículo.
     * @param bateria Porcentaje de batería inicial.
     * @param localizacion Coordenada inicial donde se encuentra la moto.
     */
    public MotoPequeña(String id, double bateria, Coordenada localizacion) {
        super(id, bateria, localizacion, false);
    }

    /** Devuelve el consumo energético por minuto de uso. */
    public double getConsumo() {
        return consumo;
    }

    /**
     * Devuelve una representación textual de la moto pequeña,
     * incluyendo su consumo de batería.
     */
    @Override
    public String toString() {
        return super.toString() + ", Consumo: " + consumo + "%/min";
    }
}
