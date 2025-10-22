import java.util.Objects;

/**
 * Clase abstracta que representa a una persona dentro del sistema de movilidad.
 * 
 * Es la clase base para todos los tipos de personas del sistema (usuarios y trabajadores).
 * Contiene atributos comunes como nombre, DNI, correo electrónico y teléfono, con sus
 * correspondientes validaciones de formato.
 * 
 * También proporciona métodos estáticos para validar formatos de entrada.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public abstract class Persona {

    private String nombre;
    private String dni;
    private String correo;
    private String telefono;

    // ---------------- Constructor ----------------

    /**
     * Crea una nueva persona validando su DNI, teléfono y correo.
     * 
     * @param nombre Nombre completo de la persona.
     * @param dni DNI en formato válido (8 números + 1 letra).
     * @param correo Correo electrónico con formato válido.
     * @param telefono Número de teléfono válido (empieza por 6 o 7, y 9 cifras).
     * @throws IllegalArgumentException si algún dato no cumple el formato.
     */
    public Persona(String nombre, String dni, String correo, String telefono) {
        if (!validarDNI(dni)) {
            throw new IllegalArgumentException("DNI inválido: debe tener 8 cifras y una letra (ej: 12345678Z)");
        }
        if (!validarTelefono(telefono)) {
            throw new IllegalArgumentException("Teléfono inválido: debe empezar por 6 o 7 y tener 9 cifras");
        }
        if (!validarCorreo(correo)) {
            throw new IllegalArgumentException("Formato de correo inválido");
        }

        this.nombre = nombre;
        this.dni = dni;
        this.correo = correo;
        this.telefono = telefono;
    }

    // ---------------- Getters y Setters ----------------

    /** Devuelve el nombre de la persona. */
    public String getNombre() {
        return nombre;
    }

    /** Asigna un nuevo nombre a la persona. */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /** Devuelve el DNI de la persona. */
    public String getDni() {
        return dni;
    }

    /** Asigna un nuevo DNI a la persona. */
    public void setDni(String dni) {
        this.dni = dni;
    }

    /** Devuelve el correo electrónico de la persona. */
    public String getCorreo() {
        return correo;
    }

    /** Asigna un nuevo correo a la persona. */
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /** Devuelve el número de teléfono de la persona. */
    public String getTelefono() {
        return telefono;
    }

    /** Asigna un nuevo número de teléfono a la persona. */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    // ---------------- Validaciones estáticas ----------------

    /**
     * Verifica si un DNI tiene el formato correcto: 8 dígitos + 1 letra.
     */
    public static boolean validarDNI(String dni) {
        return dni.matches("^[0-9]{8}[A-Za-z]$");
    }

    /**
     * Verifica si un teléfono tiene 9 cifras y empieza por 6 o 7.
     */
    public static boolean validarTelefono(String telefono) {
        return telefono.matches("^[67][0-9]{8}$");
    }

    /**
     * Verifica si un correo tiene un formato válido.
     */
    public static boolean validarCorreo(String correo) {
        return correo.toLowerCase().matches("^[a-z0-9._%+-]+@[a-z0-9.-]+\\.[a-z]{2,}$");
    }

    /**
     * Verifica que un saldo no sea negativo.
     */
    public static boolean validarSaldo(double saldo) {
        return saldo >= 0;
    }

    // ---------------- Representación y comparación ----------------

    /**
     * Devuelve una cadena con los datos básicos de la persona.
     */
    @Override
    public String toString() {
        return "Nombre: " + nombre + ", DNI: " + dni + ", Correo: " + correo + ", Teléfono: " + telefono;
    }

    /**
     * Compara dos personas por su DNI (criterio de igualdad principal).
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Persona)) return false;
        Persona persona = (Persona) o;
        return dni.equals(persona.dni);
    }

    /**
     * Genera un código hash basado en el DNI.
     */
    @Override
    public int hashCode() {
        return Objects.hash(dni);
    }
}
