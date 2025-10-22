/**
 * Clase abstracta que representa una moto eléctrica del sistema.
 * 
 * Hereda de {@code Vehiculo} y añade un atributo específico para distinguir
 * entre motos de gran cilindrada (moto grande) y de baja cilindrada (moto pequeña).
 * 
 * Las motos no están asociadas a una base. Pueden iniciar y finalizar los viajes
 * en cualquier punto del mapa, siempre que esté dentro de los límites de la ciudad.
 * 
 * Implementa Localizable, Mantenible y Reservable por herencia de Vehiculo.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public abstract class Moto extends Vehiculo {
    
    private boolean esGrande;
    
    // ---------------- Constructor ----------------
    /**
     * Crea una nueva moto eléctrica.
     * 
     * @param id Identificador único de la moto.
     * @param bateria Porcentaje de batería inicial.
     * @param localizacion Ubicación inicial de la moto.
     * @param esGrande true si es una moto grande, false si es pequeña.
     */
    public Moto(String id, double bateria, Coordenada localizacion, boolean esGrande) {
        super(id, bateria, localizacion);
        this.esGrande = esGrande;
    }

    /** Indica si la moto es de gran cilindrada. */
    public boolean isGrande() {
        return esGrande;
    }

    /** Permite cambiar el tipo de la moto (grande o pequeña). */
    public void setGrande(boolean esGrande) {
        this.esGrande = esGrande;
    }

    /**
     * Devuelve una representación textual de la moto,
     * indicando si es grande o pequeña.
     */
    @Override
    public String toString() {
        return "[Moto " + (esGrande ? "Grande" : "Pequeña") + "] " + super.toString();
    }
}
