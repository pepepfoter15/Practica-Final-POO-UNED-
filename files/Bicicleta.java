/**
 * Clase que representa una bicicleta eléctrica del sistema de movilidad.
 * 
 * Hereda de {@code Vehiculo} y se encuentra asociada a una base de estacionamiento.
 * Su consumo de batería es del 1.0% por minuto de uso.
 * 
 * Las bicicletas deben iniciar y finalizar los viajes en una base válida.
 * 
 * Implementa Localizable, Mantenible y Reservable por herencia.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public class Bicicleta extends Vehiculo {

    private Base baseActual;
    private final double consumo = 1.0;

    // ---------------- Constructor ----------------
    
    /**
     * Crea una nueva bicicleta eléctrica.
     * 
     * @param id Identificador único de la bicicleta.
     * @param bateria Nivel inicial de batería.
     * @param localizacion Coordenada de la bicicleta.
     * @param baseActual Base en la que está aparcada inicialmente.
     */
    public Bicicleta(String id, double bateria, Coordenada localizacion, Base baseActual) {
        super(id, bateria, localizacion);
        this.baseActual = baseActual;
    }

    /** Devuelve la base actual donde se encuentra la bicicleta. */
    public Base getBaseActual() {
        return baseActual;
    }

    /** Asigna una nueva base a la bicicleta. */
    public void setBaseActual(Base baseActual) {
        this.baseActual = baseActual;
    }

    /** Devuelve el consumo energético por minuto de uso. */
    public double getConsumo() {
        return consumo;
    }

    /**
     * Devuelve una representación textual de la bicicleta,
     * incluyendo su base de estacionamiento.
     */
    @Override
    public String toString() {
        return "[Bicicleta] " + super.toString() + 
               ", Base: " + (baseActual != null ? baseActual.getNombre() : "Sin base");
    }
}
