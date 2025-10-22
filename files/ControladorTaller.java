import java.util.ArrayList;

/**
 * Controlador responsable de gestionar las reparaciones del sistema de movilidad.
 * 
 * Permite registrar reparaciones de vehículos y bases, indicando el mecánico que la realiza 
 * y el coste. También actualiza automáticamente el estado del objeto reparado y ofrece
 * acceso al historial completo de reparaciones.
 * 
 * Este controlador debe ser utilizado por el administrador.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public class ControladorTaller {
    private Movilidad sistema;

    // --------------------- Constructor ---------------------
    
    /**
     * Constructor del controlador del taller.
     * 
     * @param sistema Sistema principal de movilidad que contiene toda la información.
     */
    public ControladorTaller(Movilidad sistema) {
        this.sistema = sistema;
    }

    /** 
     * Nos permite registrar una reparación realizada sobre un vehículo.
     * Se asigna a un mecánico, se indica el coste y se marca el vehículo como reparado.
     * 
     * @param vehiculo Vehículo que ha sido reparado.
     * @param mecanico Mecánico encargado de la reparación.
     * @param coste Coste total de la intervención.
     */
    public void registrarReparacionVehiculo(Vehiculo vehiculo, Mecanico mecanico, double coste) {
        sistema.registrarReparacion(vehiculo, mecanico, coste);
        vehiculo.setAveriado(false);
    }

    /**
     * Nos permite registrar una reparación sobre una base averiada.
     * Se asigna a un mecánico, se indica el coste y se actualiza su estado a operativo.
     * 
     * @param base Base que ha sido reparada.
     * @param mecanico Mecánico responsable de la intervención.
     * @param coste Coste total de la reparación.
     */
    public void registrarReparacionBase(Base base, Mecanico mecanico, double coste) {
        sistema.registrarReparacion(base, mecanico, coste);
        base.setAveriado(false);
    }

    /**
     * Nos permite consultar el historial de todas las reparaciones realizadas.
     * Incluye reparaciones de vehículos y bases, con coste y fecha.
     * 
     * @return Lista con todas las reparaciones registradas en el sistema.
     */
    public ArrayList<Reparacion> getReparaciones() {
        return sistema.getReparaciones();
    }
}
