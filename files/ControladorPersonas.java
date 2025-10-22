import java.util.ArrayList;

/**
 * Controlador que gestiona todas las operaciones relacionadas con las personas
 * registradas en el sistema: tanto usuarios como trabajadores (mecánicos, 
 * personal de mantenimiento y administradores).
 * 
 * Permite registrar, modificar, eliminar y buscar personas, así como
 * promocionar usuarios estándar a usuarios premium.
 * 
 * Este controlador forma parte del subsistema de administración.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public class ControladorPersonas {

    private Movilidad sistema;

    // --------------------- Constructor ---------------------

    /**
     * Constructor del controlador de personas.
     * 
     * @param sistema Referencia al sistema de movilidad que contiene la información.
     */
    public ControladorPersonas(Movilidad sistema) {
        this.sistema = sistema;
    }

    // ------------------ Usuarios ------------------

    /** Nos permite registrar un nuevo usuario en el sistema. */
    public void registrarUsuario(Usuario usuario) {
        sistema.registrarUsuario(usuario);
    }

    /** Nos permite eliminar un usuario existente del sistema. */
    public void eliminarUsuario(Usuario usuario) {
        sistema.eliminarUsuario(usuario);
    }

    /** Nos permite obtener la lista completa de usuarios registrados. */
    public ArrayList<Usuario> obtenerUsuarios() {
        return sistema.getUsuarios();
    }

    /** Busca un usuario en el sistema a partir de su DNI. */
    public Usuario buscarUsuarioPorDni(String dni) {
        for (Usuario u : sistema.getUsuarios()) {
            if (u.getDni().equals(dni)) {
                return u;
            }
        }
        return null;
    }

    /** Nos permite actualizar el correo electrónico de un usuario. */
    public void modificarCorreoUsuario(Usuario usuario, String nuevoCorreo) {
        usuario.setCorreo(nuevoCorreo);
    }

    /** Nos permite actualizar el número de teléfono de un usuario. */
    public void modificarTelefonoUsuario(Usuario usuario, String nuevoTelefono) {
        usuario.setTelefono(nuevoTelefono);
    }

    // ------------------ Trabajadores ------------------

    /** Busca una base por su nombre dentro del sistema. */
    public Base buscarBasePorNombre(String nombre) {
        for (Base b : sistema.getBases()) {
            if (b.getNombre().equals(nombre)) {
                return b;
            }
        }
        return null;
    }

    /** Busca un trabajador por su DNI entre todos los registrados. */
    public Trabajador buscarTrabajadorPorDni(String dni) {
        for (Trabajador t : obtenerTrabajadores()) {
            if (t.getDni().equals(dni)) {
                return t;
            }
        }
        return null;
    }

    /** Nos permite registrar un nuevo trabajador (mecánico, mantenimiento o administrador). */
    public void registrarTrabajador(Trabajador t) {
        sistema.registrarTrabajador(t);
    }

    /** Nos devuelve la lista completa de trabajadores del sistema. */
    public ArrayList<Trabajador> obtenerTrabajadores() {
        return sistema.getTrabajadores();
    }

    /** Nos permite modificar el correo electrónico de un trabajador. */
    public void modificarCorreoTrabajador(Trabajador t, String nuevoCorreo) {
        t.setCorreo(nuevoCorreo);
    }

    /** Nos permite modificar el número de teléfono de un trabajador. */
    public void modificarTelefonoTrabajador(Trabajador t, String nuevoTelefono) {
        t.setTelefono(nuevoTelefono);
    }

    // ------------------ Promociones Premium ------------------

    /** Nos devuelve los usuarios que cumplen los requisitos para ser promocionados a premium. */
    public ArrayList<Usuario> obtenerCandidatosPremium() {
        return sistema.obtenerCandidatosPremium();
    }

    /**
     * Nos permite promocionar a un usuario estándar a premium.
     * 
     * El usuario antiguo se elimina y se crea una nueva instancia como UsuarioPremium,
     * manteniendo su historial de viajes, saldo y datos personales.
     * 
     * @param dni DNI del usuario a promocionar.
     * @return true si la promoción fue realizada con éxito, false si no se pudo.
     */
    public boolean promocionarUsuarioAPremium(String dni) {
        Usuario original = buscarUsuarioPorDni(dni);
        if (original == null || original.isPremium()) {
            return false;
        }

        UsuarioPremium premium = new UsuarioPremium(
            original.getNombre(),
            original.getDni(),
            original.getCorreo(),
            original.getTelefono(),
            original.getSaldo()
        );

        for (Viaje v : original.getHistorialViajes()) {
            premium.agregarViaje(v);
        }

        sistema.eliminarUsuario(original);
        sistema.registrarUsuario(premium);
        return true;
    }
}
