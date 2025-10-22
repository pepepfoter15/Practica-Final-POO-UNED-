import java.util.*;
import java.time.*;

/**
 * Clase principal que gestiona todo el sistema de movilidad sostenible de la ciudad.
 * 
 * Se encarga de administrar usuarios, trabajadores, vehículos, bases, viajes, incidencias
 * y reparaciones. También calcula estadísticas y controla la lógica relacionada con
 * promociones premium, reservas, asignaciones, etc.
 * 
 * Todas las operaciones del sistema pasan por esta clase.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public class Movilidad {

    private ArrayList<Usuario> usuarios;
    private ArrayList<Trabajador> trabajadores;
    private ArrayList<Vehiculo> vehiculos;
    private ArrayList<Base> bases;
    private ArrayList<Reparacion> reparaciones;
    private ArrayList<Viaje> viajes;
    private ArrayList<Incidencia> incidencias = new ArrayList<>();
    private Map<Coordenada, Base> mapaCoordenadasBase = new HashMap<>();

    // --------------------- Constructor ---------------------

    /** Constructor principal que inicializa todas las listas del sistema. */
    public Movilidad() {
        usuarios = new ArrayList<>();
        trabajadores = new ArrayList<>();
        vehiculos = new ArrayList<>();
        bases = new ArrayList<>();
        reparaciones = new ArrayList<>();
        viajes = new ArrayList<>();
    }

    // --------------------- Gestión de Usuarios ---------------------

    /** Nos permite registrar un nuevo usuario en el sistema. */
    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    /** Elimina un usuario del sistema. */
    public void eliminarUsuario(Usuario usuario) {
        usuarios.remove(usuario);
    }

    /** Elimina un usuario a partir de su DNI. */
    public void eliminarUsuario(String dni) {
        usuarios.removeIf(u -> u.getDni().equalsIgnoreCase(dni));
    }

    /** Devuelve la lista completa de usuarios registrados. */
    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }

    // --------------------- Gestión de Trabajadores ---------------------

    /** Nos permite registrar un nuevo trabajador (mecánico, mantenimiento o administrador). */
    public void registrarTrabajador(Trabajador trabajador) {
        trabajadores.add(trabajador);
    }

    /** Elimina un trabajador del sistema según su DNI. */
    public void eliminarTrabajador(String dni) {
        trabajadores.removeIf(t -> t.getDni().equalsIgnoreCase(dni));
    }

    /** Devuelve la lista completa de trabajadores registrados. */
    public ArrayList<Trabajador> getTrabajadores() {
        return trabajadores;
    }

    // --------------------- Gestión de Vehículos ---------------------

    /** Registra un nuevo vehículo en la flota. */
    public void registrarVehiculo(Vehiculo v) {
        vehiculos.add(v);
    }

    /** Devuelve todos los vehículos del sistema. */
    public ArrayList<Vehiculo> getVehiculos() {
        return vehiculos;
    }

    /** Elimina un vehículo a partir de su ID. */
    public void eliminarVehiculo(String id) {
        vehiculos.removeIf(v -> v.getIdentificador().equals(id));
    }

    /** Busca un vehículo en el sistema por su ID. */
    public Vehiculo buscarVehiculoPorId(String id) {
        for (Vehiculo v : vehiculos) {
            if (v.getIdentificador().equals(id)) return v;
        }
        return null;
    }

    /** Devuelve los vehículos que están actualmente en uso (asociados a un usuario). */
    public ArrayList<Vehiculo> getVehiculosEnUso() {
        ArrayList<Vehiculo> enUso = new ArrayList<>();
        for (Vehiculo v : vehiculos) {
            if (v.getUsuarioActual() != null) {
                enUso.add(v);
            }
        }
        return enUso;
    }

    /** Devuelve la lista de vehículos disponibles para un usuario según su tipo. */
    public ArrayList<Vehiculo> getVehiculosDisponibles(Usuario usuario) {
        ArrayList<Vehiculo> disponibles = new ArrayList<>();
        for (Vehiculo v : vehiculos) {
            if (!v.isAveriado() && !v.isReservado()) {
                if (usuario instanceof UsuarioPremium && v.getBateria() >= 10.0) {
                    disponibles.add(v);
                } else if (!(usuario instanceof UsuarioPremium) && v.getBateria() >= 20.0) {
                    disponibles.add(v);
                }
            }
        }
        return disponibles;
    }

    /** Devuelve los vehículos que han estado en uso durante un período de tiempo. */
    public ArrayList<Vehiculo> getVehiculosEnUsoEntre(LocalDateTime inicio, LocalDateTime fin) {
        ArrayList<Vehiculo> resultado = new ArrayList<>();
        for (Viaje v : viajes) {
            if ((v.getInicio().isBefore(fin) || v.getInicio().isEqual(fin)) &&
                (v.getFin().isAfter(inicio) || v.getFin().isEqual(inicio))) {
                resultado.add(v.getVehiculo());
            }
        }
        return resultado;
    }

    // --------------------- Gestión de Bases ---------------------

    /** Registra una nueva base en el sistema. */
    public void registrarBase(Base base) {
        bases.add(base);
        mapaCoordenadasBase.put(base.getUbicacion(), base);
    }

    /** Devuelve la lista de bases del sistema. */
    public ArrayList<Base> getBases() {
        return bases;
    }

    /** Elimina una base a partir de su nombre. */
    public void eliminarBase(String nombre) {
        Iterator<Base> it = bases.iterator();
        while (it.hasNext()) {
            Base b = it.next();
            if (b.getNombre().equals(nombre)) {
                it.remove();
                mapaCoordenadasBase.remove(b.getUbicacion());
                break;
            }
        }
    }

    /** Busca una base por su nombre. */
    public Base buscarBasePorNombre(String nombre) {
        for (Base b : bases) {
            if (b.getNombre().equals(nombre)) return b;
        }
        return null;
    }

    /** Busca una base por su coordenada. */
    public Base buscarBasePorCoordenada(Coordenada coord) {
        return mapaCoordenadasBase.get(coord);
    }

    /** Devuelve las bases que tienen hueco y no están averiadas. */
    public ArrayList<Base> getBasesDisponibles() {
        ArrayList<Base> resultado = new ArrayList<>();
        for (Base b : bases) {
            if (b.hayHueco() && !b.isAveriado()) {
                resultado.add(b);
            }
        }
        return resultado;
    }

    /** Busca la base en la que está aparcado un vehículo determinado. */
    public Base buscarBasePorVehiculo(Vehiculo vehiculo) {
        for (Base base : bases) {
            if (base.contieneVehiculo(vehiculo.getIdentificador())) {
                return base;
            }
        }
        return null;
    }

    // --------------------- Gestión de Reparaciones ---------------------

    /** Registra una reparación sobre un vehículo, con coste y mecánico asignado. */
    public void registrarReparacion(Vehiculo vehiculo, Mecanico mecanico, double coste) {
        Reparacion reparacion = new Reparacion(vehiculo, mecanico, coste, LocalDateTime.now());
        mecanico.registrarReparacion(reparacion);
        reparaciones.add(reparacion);
    }

    /** Registra una reparación sobre una base, con coste y mecánico asignado. */
    public void registrarReparacion(Base base, Mecanico mecanico, double coste) {
        Reparacion reparacion = new Reparacion(base, mecanico, coste, LocalDateTime.now());
        mecanico.registrarReparacion(reparacion);
        reparaciones.add(reparacion);
    }

    /** Devuelve el historial completo de reparaciones realizadas en el sistema. */
    public ArrayList<Reparacion> getReparaciones() {
        return reparaciones;
    }

    // --------------------- Gestión de Viajes ---------------------

    /** Registra un viaje y lo añade al historial del usuario. */
    public void registrarViaje(Viaje viaje) {
        viajes.add(viaje);
        viaje.getUsuario().agregarViaje(viaje);
    }

    /** Devuelve todos los viajes registrados en el sistema. */
    public ArrayList<Viaje> getViajes() {
        return viajes;
    }

    /** Devuelve el historial de viajes de un usuario concreto. */
    public ArrayList<Viaje> getHistorialViajes(Usuario usuario) {
        return usuario.getHistorialViajes();
    }

    // --------------------- Gestión de Incidencias ---------------------

    /** Registra una incidencia comunicada por un usuario. */
    public void registrarIncidencia(Incidencia i) {
        incidencias.add(i);
    }

    /** Devuelve todas las incidencias registradas en el sistema. */
    public ArrayList<Incidencia> getIncidencias() {
        return incidencias;
    }

    // --------------------- Estadísticas ---------------------

    /** Devuelve un mapa con el número de veces que se ha llegado a cada base. */
    public HashMap<Base, Integer> estadisticaDemandaBases() {
        HashMap<Base, Integer> mapa = new HashMap<>();
        for (Viaje v : viajes) {
            Base destino = v.getBaseFin();
            if (destino != null) {
                mapa.put(destino, mapa.getOrDefault(destino, 0) + 1);
            }
        }
        return mapa;
    }

    /** Devuelve un mapa con la frecuencia de uso de cada vehículo. */
    public HashMap<Vehiculo, Integer> estadisticaVehiculosUsados() {
        HashMap<Vehiculo, Integer> mapa = new HashMap<>();
        for (Viaje v : viajes) {
            Vehiculo vehiculo = v.getVehiculo();
            mapa.put(vehiculo, mapa.getOrDefault(vehiculo, 0) + 1);
        }
        return mapa;
    }

    /** Calcula el coste total acumulado por cada usuario y vehículo. */
    public Map<Usuario, Map<Vehiculo, Double>> getCostePorVehiculoYUsuario() {
        Map<Usuario, Map<Vehiculo, Double>> resultado = new HashMap<>();
        for (Viaje viaje : viajes) {
            Usuario usuario = viaje.getUsuario();
            Vehiculo vehiculo = viaje.getVehiculo();
            double coste = viaje.getCoste();
            resultado.putIfAbsent(usuario, new HashMap<>());
            Map<Vehiculo, Double> mapaVehiculos = resultado.get(usuario);
            mapaVehiculos.put(vehiculo, mapaVehiculos.getOrDefault(vehiculo, 0.0) + coste);
        }
        return resultado;
    }

    // --------------------- Promoción a Usuario Premium ---------------------

    /** Devuelve los usuarios que cumplen al menos una condición para ser premium. */
    public ArrayList<Usuario> obtenerCandidatosPremium() {
        ArrayList<Usuario> candidatos = new ArrayList<>();
        for (Usuario u : usuarios) {
            if (!u.isPremium()) {
                if (cumpleCondicion1(u) || cumpleCondicion2(u) || cumpleCondicion3(u)) {
                    candidatos.add(u);
                }
            }
        }
        return candidatos;
    }

    /** Comprueba si un usuario ha realizado al menos 15 viajes en el último mes. */
    public boolean cumpleCondicion1(Usuario u) {
        LocalDate hoy = LocalDate.now();
        return u.getHistorialViajes().stream()
            .filter(v -> v.getInicio().toLocalDate().isAfter(hoy.minusMonths(1)))
            .count() >= 15;
    }

    /** Comprueba si un usuario ha hecho al menos 10 viajes al mes durante 3 meses seguidos. */
    public boolean cumpleCondicion2(Usuario u) {
        for (int i = 1; i <= 3; i++) {
            final int mesOffset = i;
            long viajesEnMes = u.getHistorialViajes().stream()
                .filter(v -> {
                    LocalDate fecha = v.getInicio().toLocalDate();
                    YearMonth mes = YearMonth.now().minusMonths(mesOffset);
                    return YearMonth.from(fecha).equals(mes);
                })
                .count();
            if (viajesEnMes < 10) return false;
        }
        return true;
    }

    /** Comprueba si el usuario ha utilizado los 3 tipos de vehículo durante 6 meses seguidos. */
    public boolean cumpleCondicion3(Usuario u) {
        Set<String> tiposUsados = new HashSet<>();
        for (int i = 1; i <= 6; i++) {
            YearMonth mes = YearMonth.now().minusMonths(i);
            for (Viaje v : u.getHistorialViajes()) {
                LocalDate fecha = v.getInicio().toLocalDate();
                if (YearMonth.from(fecha).equals(mes)) {
                    String tipo = v.getVehiculo().getClass().getSimpleName();
                    if (tipo.contains("Moto")) tiposUsados.add("Moto");
                    else tiposUsados.add(tipo);
                }
            }
        }
        return tiposUsados.contains("Moto") && tiposUsados.contains("Bicicleta") && tiposUsados.contains("Patinete");
    }
}
