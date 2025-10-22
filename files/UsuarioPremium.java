import java.time.LocalDateTime;

/**
 * Clase que representa a un usuario premium del sistema de movilidad.
 * 
 * Hereda de {@code Usuario} e incorpora la posibilidad de reservar vehículos
 * durante un período de hasta 20 minutos, además de aplicar descuentos especiales.
 * 
 * Este tipo de usuario también puede usar vehículos con batería inferior al 20%.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public class UsuarioPremium extends Usuario {

    private Vehiculo vehiculoReservado;
    private LocalDateTime horaReserva;

    // ---------------- Constructor ----------------

    /**
     * Crea un nuevo usuario premium con sus datos personales y saldo inicial.
     * 
     * @param nombre Nombre del usuario.
     * @param dni DNI del usuario.
     * @param correo Correo electrónico.
     * @param telefono Número de teléfono.
     * @param saldo Saldo inicial.
     */
    public UsuarioPremium(String nombre, String dni, String correo, String telefono, double saldo) {
        super(nombre, dni, correo, telefono, saldo, true); // premium = true
        this.vehiculoReservado = null;
        this.horaReserva = null;
    }

    // ---------------- Gestión de reservas ----------------

    /** Devuelve el vehículo actualmente reservado por el usuario. */
    public Vehiculo getVehiculoReservado() {
        return vehiculoReservado;
    }

    /**
     * Asigna un vehículo como reservado por el usuario.
     * También establece la hora de reserva actual.
     */
    public void setVehiculoReservado(Vehiculo vehiculo) {
        this.vehiculoReservado = vehiculo;
        this.horaReserva = LocalDateTime.now();
    }

    /** Cancela cualquier reserva activa. */
    public void cancelarReserva() {
        this.vehiculoReservado = null;
        this.horaReserva = null;
    }

    /** Devuelve la hora en que se realizó la reserva. */
    public LocalDateTime getHoraReserva() {
        return horaReserva;
    }

    /**
     * Indica si la reserva sigue activa (menos de 20 minutos desde su creación).
     * 
     * @return true si la reserva no ha expirado, false si ha caducado.
     */
    public boolean tieneReservaActiva() {
        if (vehiculoReservado == null || horaReserva == null) {
            return false;
        }
        LocalDateTime ahora = LocalDateTime.now();
        return horaReserva.plusMinutes(20).isAfter(ahora);
    }

    // ---------------- Representación textual ----------------

    /**
     * Muestra la información del usuario premium y su reserva actual si existe.
     */
    @Override
    public String toString() {
        String base = super.toString();
        String reservaInfo = (tieneReservaActiva())
            ? ", Vehículo reservado: " + vehiculoReservado.getIdentificador() + " hasta " + horaReserva.plusMinutes(20)
            : ", Sin reserva activa";
        return base + reservaInfo;
    }
}
