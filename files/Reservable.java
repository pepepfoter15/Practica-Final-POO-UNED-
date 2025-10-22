/**
 * Interface que indica que un objeto puede ser reservado por un usuario del sistema.
 * 
 * Se aplica a entidades que deben quedar bloqueadas temporalmente para un único usuario,
 * como los vehículos en el caso de los usuarios premium, durante un tiempo determinado.
 * 
 * Esta interfaz ayuda a unificar el tratamiento de reservas, incluyendo lógica temporal
 * y asociación con el usuario que la realiza.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public interface Reservable {

    /**
     * Establece el estado de reserva del objeto.
     * @param reservado true si está reservado, false si no.
     */
    public void setReservado(boolean reservado);

    /**
     * Comprueba si el objeto está actualmente reservado.
     * @return true si está reservado, false si no.
     */
    public boolean isReservado();

    /**
     * Asigna el usuario que ha reservado el objeto.
     * @param usuario que realiza la reserva.
     */
    public void setUsuarioReserva(Usuario usuario);

    /**
     * Devuelve el usuario que ha reservado el objeto.
     * @return usuario con reserva activa, o null.
     */
    public Usuario getUsuarioReserva();

    /**
     * Establece la hora en que se realizó la reserva.
     * @param horaReserva marca temporal.
     */
    public void setHoraReserva(java.time.LocalDateTime horaReserva);

    /**
     * Devuelve la hora en la que se realizó la reserva.
     * @return hora de la reserva.
     */
    public java.time.LocalDateTime getHoraReserva();
}
