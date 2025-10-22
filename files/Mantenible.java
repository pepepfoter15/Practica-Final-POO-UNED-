/**
 * Interface para objetos que pueden estar averiados o en estado de mantenimiento.
 * 
 * Permite establecer y consultar el estado de avería o funcionamiento de entidades
 * como vehículos y bases, facilitando su control y gestión desde vistas o controladores.
 * 
 * Se puede usar para filtrar elementos operativos o detectar elementos problemáticos.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public interface Mantenible {

    /**
     * Indica si el objeto está averiado.
     * @return true si está averiado, false si está operativo.
     */
    public boolean isAveriado();

    /**
     * Establece el estado de avería del objeto.
     * @param averiado true para marcar como averiado, false para operativo.
     */
    public void setAveriado(boolean averiado);
}
