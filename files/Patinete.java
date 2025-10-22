/**
 * Clase que representa un patinete eléctrico del sistema de movilidad.
 * 
 * Hereda de {@code Vehiculo} y está asociado a una base de aparcamiento.
 * Su consumo de batería es del 0.5% por minuto de uso.
 * 
 * Los patinetes deben iniciar y finalizar los viajes en bases válidas.
 * 
 * Implementa Localizable, Mantenible y Reservable por herencia.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public class Patinete extends Vehiculo {

    private Base baseActual;
    private final double consumo = 0.5;

    // ---------------- Constructor ----------------

    /**
     * Crea un nuevo patinete eléctrico.
     * 
     * @param id Identificador único del patinete.
     * @param bateria Nivel de batería inicial.
     * @param localizacion Ubicación inicial del patinete.
     * @param baseActual Base en la que se encuentra aparcado.
     */
    public Patinete(String id, double bateria, Coordenada localizacion, Base baseActual) {
        super(id, bateria, localizacion);
        this.baseActual = baseActual;
    }

    /** Devuelve la base actual del patinete. */
    public Base getBaseActual() {
        return baseActual;
    }

    /** Asigna una nueva base al patinete. */
    public void setBaseActual(Base baseActual) {
        this.baseActual = baseActual;
    }

    /** Devuelve el consumo energético del patinete por minuto de uso. */
    public double getConsumo() {
        return consumo;
    }

    /**
     * Devuelve una representación textual del patinete,
     * incluyendo su base de aparcamiento actual.
     */
    @Override
    public String toString() {
        return "[Patinete] " + super.toString() +
               ", Base: " + (baseActual != null ? baseActual.getNombre() : "Sin base");
    }
}
