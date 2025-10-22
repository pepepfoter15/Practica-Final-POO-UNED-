/**
 * Interface que representa la capacidad de un objeto para ser ubicado en el mapa de la ciudad.
 * 
 * Esta interfaz debe ser implementada por cualquier entidad que tenga una localización física,
 * como vehículos o bases, permitiendo acceder a su coordenada y modificarla si es necesario.
 * 
 * Es útil para calcular distancias o mostrar elementos en una interfaz gráfica basada en el plano urbano.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public interface Localizable {
    
    /**
     * Devuelve la coordenada actual del objeto.
     * @return la localización actual en el plano.
     */
    public Coordenada getLocalizacionActual();

    /**
     * Establece una nueva coordenada como posición actual del objeto.
     * @param coordenada nueva ubicación.
     */
    public void setLocalizacionActual(Coordenada coordenada);
}
