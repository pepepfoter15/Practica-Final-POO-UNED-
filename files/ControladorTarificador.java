/**
 * Controlador que gestiona la aplicación de tarifas y descuentos del sistema.
 * 
 * Define las tarifas base por tipo de vehículo y los descuentos aplicables 
 * a usuarios premium. Esta lógica se utiliza al finalizar un viaje para 
 * calcular el coste total según la duración y el tipo de vehículo usado.
 * 
 * Accede al sistema principal para obtener el descuento configurado por el administrador.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public class ControladorTarificador {

    private Movilidad sistema;

    // --------------------- Constructor ---------------------
    
    /**
     * Constructor del controlador de tarifas.
     * 
     * @param sistema Sistema principal que contiene los datos del administrador.
     */
    public ControladorTarificador(Movilidad sistema) {
        this.sistema = sistema;
    }

    /**
     * Nos permite obtener la tarifa base por minuto para un tipo concreto de vehículo.
     * 
     * @param tipo Clase del vehículo (por ejemplo, Bicicleta.class, MotoGrande.class...).
     * @return Tarifa base en euros por minuto para ese tipo.
     */
    public double obtenerTarifa(Class<? extends Vehiculo> tipo) {
        if (tipo.equals(Bicicleta.class)) return 0.25;
        else if (tipo.equals(Patinete.class)) return 0.15;
        else if (tipo.equals(MotoGrande.class)) return 1.00;
        else if (tipo.equals(MotoPequeña.class)) return 0.70;
        return 0.0;
    }

    /**
     * Nos permite obtener el porcentaje de descuento que se aplica
     * a los usuarios premium según el tipo de vehículo.
     * 
     * El descuento lo define el administrador del sistema.
     * 
     * @param tipo Clase del vehículo para el que se consulta el descuento.
     * @return Porcentaje de descuento (entre 0 y 100).
     */
    public double obtenerDescuentoPremium(Class<? extends Vehiculo> tipo) {
        for (Trabajador t : sistema.getTrabajadores()) {
            if (t instanceof Administrador) {
                return ((Administrador) t).obtenerDescuento(tipo);
            }
        }
        return 0.0;
    }

    /**
     * Calcula el coste total de un viaje según el usuario, el tipo de vehículo 
     * y la duración del viaje en minutos.
     * 
     * Si el usuario es premium, se aplica el descuento correspondiente.
     * 
     * @param usuario Usuario que ha realizado el viaje.
     * @param tipo Tipo de vehículo utilizado (clase concreta).
     * @param minutos Duración del viaje en minutos.
     * @return Coste total del viaje en euros.
     */
    public double calcularCoste(Usuario usuario, Class<? extends Vehiculo> tipo, int minutos) {
        double tarifaBase = obtenerTarifa(tipo);
        if (usuario.isPremium()) {
            double descuento = obtenerDescuentoPremium(tipo);
            tarifaBase = tarifaBase * (1 - descuento / 100.0);
        }
        return tarifaBase * minutos;
    }
}
