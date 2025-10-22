import java.time.LocalDateTime;
import java.util.*;

/**
 * Vista textual que proporciona las funcionalidades disponibles para el rol de Mecánico
 * dentro del sistema de movilidad sostenible.
 * 
 * Esta clase permite a los mecánicos realizar tareas operativas relacionadas con el 
 * mantenimiento correctivo del sistema. Las acciones disponibles están centradas en la
 * reparación de vehículos y bases averiadas, así como en la gestión de la actividad
 * técnica que implica su intervención.
 * 
 * La clase interactúa directamente con los siguientes componentes:
 * - {@link Mecanico}: instancia que representa al trabajador autenticado.
 * - {@link ControladorTaller}: permite registrar oficialmente reparaciones en el sistema.
 * - {@link ControladorPersonas}: usado opcionalmente para consultar o actualizar datos
 *   de las bases asignadas al mecánico.
 * 
 * Internamente mantiene registros temporales para:
 * - Costes de reparación de vehículos y bases antes de su facturación.
 * - Tiempos de inactividad declarados durante las intervenciones técnicas.
 * 
 * El menú de esta vista ofrece las siguientes operaciones al mecánico:
 * 
 * - Visualizar los vehículos que tiene asignados para reparar.
 * - Consultar las bases asignadas que requieren intervención.
 * - Confirmar la recogida de un vehículo para su reparación.
 * - Simular el desplazamiento a una base para realizar una intervención técnica.
 * - Definir el período de inactividad de un vehículo o base.
 * - Generar y registrar una factura de reparación con su coste asociado.
 * 
 * Esta vista se ejecuta en bucle hasta que el mecánico decide salir,
 * permitiéndole trabajar sobre los elementos asignados de forma interactiva.
 * 
 * Esta clase actúa como interfaz entre el operario y el modelo de dominio,
 * facilitando las acciones correctivas necesarias sobre el sistema.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */

public class VistaMecanico {

    private Mecanico mecanico;
    private ControladorTaller ctrlTaller;
    private ControladorPersonas ctrlPersonas;
    private Scanner sc;
    private Map<Vehiculo, Double> costesReparacion;
    private Map<Base, Double> costesBaseReparacion;
    private Map<Vehiculo, LocalDateTime> tiemposInactividadVehiculos;
    private Map<Base, LocalDateTime> tiemposInactividadBases;

    // --------------------- Constructor ---------------------
    public VistaMecanico(Mecanico mecanico, ControladorTaller ctrlTaller, ControladorPersonas ctrlPersonas) {
        this.mecanico = mecanico;
        this.ctrlTaller = ctrlTaller;
        this.ctrlPersonas = ctrlPersonas;
        this.sc = new Scanner(System.in);
        this.costesReparacion = new HashMap<>();
        this.costesBaseReparacion = new HashMap<>();
        this.tiemposInactividadVehiculos = new HashMap<>();
        this.tiemposInactividadBases = new HashMap<>();
    }

    /**
     * Muestra el menú de opciones disponibles para el mecánico.
     * Cada opción está asociada a un procedimiento concreto.
     */
    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("\n===== Menú del Mecánico =====");
            System.out.println("===== Bienvenido " + mecanico.getNombre() + " =====\n");
            System.out.println("1. Ver vehículos asignados");
            System.out.println("2. Ver bases asignadas");
            System.out.println("3. Recogida de un vehículo para reparación");
            System.out.println("4. Desplazamiento a una base para reparación");
            System.out.println("5. Definir período de inactividad");
            System.out.println("6. Generar factura");
            System.out.println("0. Salir al menú principal");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    mostrarVehiculosAsignados();
                    break;
                case 2:
                    mostrarBasesAsignadas();
                    break;
                case 3:
                    recogerVehiculoParaReparacion();
                    break;
                case 4:
                    repararBaseAsignada();
                    break;
                case 5:
                    definirInactividad();
                    break;
                case 6:
                    generarFactura();
                    break;
                case 0:
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }
        } while (opcion != 0);
    }

    /** Muestra los vehículos actualmente asignados al mecánico. */
    private void mostrarVehiculosAsignados() {
        System.out.println("\nVehículos asignados al mecánico:");
        if (mecanico.getVehiculosAsignados().isEmpty()) {
            System.out.println("(No hay vehículos asignados)");
        } else {
            mecanico.getVehiculosAsignados().forEach(System.out::println);
        }
    }

    /** Muestra las bases actualmente asignadas al mecánico. */
    private void mostrarBasesAsignadas() {
        System.out.println("\nBases asignadas al mecánico:");
        if (mecanico.getBasesAsignadas().isEmpty()) {
            System.out.println("(No hay bases asignadas)");
        } else {
            mecanico.getBasesAsignadas().forEach(System.out::println);
        }
    }

    /** Permite recoger un vehículo asignado para su reparación, introduciendo el coste. */
    private void recogerVehiculoParaReparacion() {
        System.out.print("\nID del vehículo a reparar: ");
        String idVehiculo = sc.nextLine();
        Vehiculo vehiculo = buscarVehiculoAsignado(idVehiculo);
        if (vehiculo != null) {
            System.out.print("Coste de la reparación (€): ");
            double coste = sc.nextDouble();
            sc.nextLine();
            ctrlTaller.registrarReparacionVehiculo(vehiculo, mecanico, coste);
            costesReparacion.put(vehiculo, coste);
            vehiculo.setLocalizacionActual(new Coordenada(6, 6));
            System.out.println("Reparación registrada. Vehículo trasladado al taller (6,6).");
        } else {
            System.out.println("Vehículo no encontrado entre los asignados.");
        }
    }

    /** Permite reparar una base averiada, calculando desplazamiento y coste. */
    private void repararBaseAsignada() {
        System.out.print("\nNombre de la base a reparar: ");
        String nombreBase = sc.nextLine();
        Base base = ctrlPersonas.buscarBasePorNombre(nombreBase);
        if (base != null && base.isAveriado()) {
            double minutos = new Coordenada(6, 6).tiempoViajeAMinutos(base.getUbicacion());
            System.out.printf("Tiempo estimado de viaje al taller: %.1f minutos\n", minutos);
            System.out.print("Coste de la reparación (€): ");
            double coste = sc.nextDouble();
            sc.nextLine();
            ctrlTaller.registrarReparacionBase(base, mecanico, coste);
            costesBaseReparacion.put(base, coste);
            System.out.println("Reparación registrada.");
        } else {
            System.out.println("Base no encontrada o no está averiada.");
        }
    }

    /** Define el período de inactividad de un vehículo o una base. */
    private void definirInactividad() {
        System.out.print("\nID del vehículo o nombre de la base: ");
        String id = sc.nextLine();
        System.out.print("Días estimados de inactividad: ");
        long dias = sc.nextLong();
        sc.nextLine();
        LocalDateTime disponibleDesde = LocalDateTime.now().plusDays(dias);

        Vehiculo v = buscarVehiculoAsignado(id);
        if (v != null) {
            v.setAveriado(true);
            tiemposInactividadVehiculos.put(v, disponibleDesde);
            System.out.println("Vehículo marcado como averiado hasta: " + disponibleDesde);
            return;
        }

        for (Base b : mecanico.getBasesAsignadas()) {
            if (b.getNombre().equalsIgnoreCase(id)) {
                b.setAveriado(true);
                tiemposInactividadBases.put(b, disponibleDesde);
                System.out.println("Base marcada como en reparación hasta: " + disponibleDesde);
                return;
            }
        }

        System.out.println("Elemento no encontrado.");
    }

    /** Genera una factura de reparación, ya sea para un vehículo o una base. */
    private void generarFactura() {
        System.out.println("\n¿Desea generar factura para un:");
        System.out.println("1. Vehículo");
        System.out.println("2. Base");
        System.out.print("Seleccione una opción: ");
        int tipo = sc.nextInt();
        sc.nextLine();

        if (tipo == 1) generarFacturaVehiculo();
        else if (tipo == 2) generarFacturaBase();
        else System.out.println("Opción no válida.");
    }

    /** Genera la factura para un vehículo reparado. */
    private void generarFacturaVehiculo() {
        System.out.print("ID del vehículo reparado: ");
        String id = sc.nextLine();
        Vehiculo v = buscarVehiculoAsignado(id);
        if (v != null && costesReparacion.containsKey(v)) {
            double coste = costesReparacion.get(v);
            mostrarFactura("Vehículo", v.getIdentificador(), coste, tiemposInactividadVehiculos.get(v));
        } else {
            System.out.println("Vehículo no encontrado o sin coste registrado.");
        }
    }

    /** Genera la factura para una base reparada. */
    private void generarFacturaBase() {
        System.out.print("Nombre de la base reparada: ");
        String nombre = sc.nextLine();
        Base b = ctrlPersonas.buscarBasePorNombre(nombre);
        if (b != null && costesBaseReparacion.containsKey(b)) {
            double coste = costesBaseReparacion.get(b);
            mostrarFactura("Base", b.getNombre(), coste, tiemposInactividadBases.get(b));
        } else {
            System.out.println("Base no encontrada o sin coste registrado.");
        }
    }

    /**
     * Muestra en pantalla la factura detallada de reparación.
     *
     * @param tipo      Tipo del elemento ("Vehículo" o "Base")
     * @param id        ID o nombre del elemento
     * @param coste     Coste de la reparación
     * @param disponible Fecha estimada de disponibilidad
     */
    private void mostrarFactura(String tipo, String id, double coste, LocalDateTime disponible) {
        LocalDateTime ahora = LocalDateTime.now();
        System.out.printf("\n====== FACTURA DE REPARACIÓN (%s) ======\n", tipo.toUpperCase());
        System.out.printf("Elemento: %s\n", tipo);
        System.out.printf("ID/Nombre: %s\n", id);
        System.out.printf("Técnico: %s\n", mecanico.getNombre());
        System.out.printf("Fecha: %s\n", ahora.toLocalDate());
        System.out.printf("Hora: %s\n", ahora.toLocalTime());
        if (disponible != null && disponible.isAfter(ahora)) {
            long dias = java.time.temporal.ChronoUnit.DAYS.between(ahora, disponible);
            long horas = java.time.temporal.ChronoUnit.HOURS.between(ahora, disponible) % 24;
            long minutos = java.time.temporal.ChronoUnit.MINUTES.between(ahora, disponible) % 60;
            System.out.printf("Duración estimada de inactividad: %d días, %d horas y %d minutos\n", dias, horas, minutos);
        }
        System.out.printf("Coste total: %.2f €\n", coste);
        System.out.println("========================================\n");
    }

    /**
     * Busca un vehículo asignado al mecánico por su ID.
     * @param id Identificador del vehículo
     * @return El vehículo si está asignado, null en caso contrario
     */
    private Vehiculo buscarVehiculoAsignado(String id) {
        for (Vehiculo v : mecanico.getVehiculosAsignados()) {
            if (v.getIdentificador().equals(id)) return v;
        }
        return null;
    }
}
