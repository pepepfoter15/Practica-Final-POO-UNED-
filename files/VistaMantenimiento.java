import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;
import java.time.LocalDateTime;

/**
 * Vista textual para el perfil de un encargado de mantenimiento del sistema.
 * 
 * Esta clase permite a los usuarios con rol de mantenimiento gestionar vehículos asignados,
 * incluyendo:
 * - Visualización de los vehículos asignados para revisión o recarga.
 * - Recogida de un vehículo con problemas y traslado al taller.
 * - Definición de un periodo estimado de inactividad para marcar como averiado.
 * - Devolución de vehículos ya operativos a coordenadas o a una base disponible.
 * 
 * Se accede a través de un menú interactivo por consola y opera directamente sobre la instancia
 * del trabajador {@code Mantenimiento}. Usa mapas auxiliares para registrar inactividad estimada.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */

public class VistaMantenimiento {

    private Mantenimiento mantenimiento;
    private Scanner sc;
    private Map<Vehiculo, LocalDateTime> tiemposInactividad = new HashMap<>();

    // --------------------- Constructor ---------------------
    
    public VistaMantenimiento(Mantenimiento empleado) {
        this.mantenimiento = empleado;
        this.sc = new Scanner(System.in);
    }

    /**
     * Muestra el menú principal del empleado de mantenimiento.
     * Cada opción se redirige a un método independiente.
     */
    
    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("\n===== Menú Encargado de Mantenimiento =====");
            System.out.println("===== Bienvenido " + mantenimiento.getNombre() +" =====\n");
            System.out.println("1. Ver vehículos asignados para mantenimiento");
            System.out.println("2. Recoger vehículo para mantenimiento");
            System.out.println("3. Definir período de inactividad de vehículo");
            System.out.println("4. Devolver vehículo a base o coordenadas");
            System.out.println("0. Salir al menú principal");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    mostrarVehiculosAsignados();
                    break;
                case 2:
                    recogerVehiculo();
                    break;
                case 3:
                    definirInactividadVehiculo();
                    break;
                case 4:
                    devolverVehiculo();
                    break;
                case 0:
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }

    /** Le permite al empleado de mantenimiento ver los vehículos que tiene asignados.*/    
    private void mostrarVehiculosAsignados() {
        System.out.println("\nVehículos asignados al encargado de mantenimiento:");
        for (Vehiculo v : mantenimiento.getVehiculosAsignados()) {
            System.out.println(v);
        }
    }

    /** Esta función permite al empleado de mantenimiento recoger un vehiculo y mandarlo al taller comentandole el motivo de la baja.*/  
    private void recogerVehiculo() {
        System.out.print("\nID del vehículo a recoger: ");
        String idRecogida = sc.nextLine();
        Vehiculo vRecogida = buscarVehiculoAsignado(idRecogida);
        if (vRecogida != null) {
            mantenimiento.añadirRecogida(vRecogida);
            vRecogida.setLocalizacionActual(new Coordenada(6, 6));
            System.out.println("\n===== RECOGIDA DE VEHÍCULO =====");
            System.out.println("ID del vehículo: " + vRecogida.getIdentificador());
            if (vRecogida.getBateria() < 20.0) {
                System.out.println("Motivo: batería baja (" + vRecogida.getBateria() + "%)");
            }
            if (vRecogida.isAveriado()) {
                System.out.println("Motivo: vehículo averiado.");
            }
            System.out.println("Vehículo trasladado al taller en coordenadas (6,6).");
            System.out.println("Añadido a la lista de recogidas para mantenimiento.");
            System.out.println("==================================\n");
        } else {
            System.out.println("Vehículo no encontrado entre los asignados.");
        }
    }

    /** Esta función permite al empleado de mantenimiento definir los días inactividad que tienen los vehículos.*/  
    private void definirInactividadVehiculo() {
        System.out.print("\nID del vehículo para definir inactividad: ");
        String idInactivo = sc.nextLine();
        Vehiculo vInactivo = buscarVehiculoAsignado(idInactivo);
        if (vInactivo != null) {
            System.out.print("Días estimados de inactividad: ");
            long dias = sc.nextLong();
            sc.nextLine();
            LocalDateTime disponibleDesde = LocalDateTime.now().plusDays(dias);
            tiemposInactividad.put(vInactivo, disponibleDesde);
            vInactivo.setAveriado(true);
            System.out.println("Vehículo marcado como inactivo.");
            System.out.println("Estará disponible a partir de: " + disponibleDesde);
        } else {
            System.out.println("Vehículo no encontrado entre los asignados.");
        }
    }

    /** Esta función permite al empleado de mantenimiento devolver el vehículo a una base o coordenada concreta correctamente operativo.*/  
    private void devolverVehiculo() {
        System.out.print("ID del vehículo a devolver: ");
        String idVehiculo = sc.nextLine();
        Vehiculo vehiculo = mantenimiento.buscarVehiculoAsignadoPorId(idVehiculo);

        if (vehiculo == null) {
            System.out.println("Vehículo no asignado o no existe.");
            return;
        }

        String tipoVehiculo = vehiculo.getClass().getSimpleName().toLowerCase();
        System.out.println("Tipo de vehículo detectado: " + tipoVehiculo);

        if (vehiculo instanceof Moto) {
            System.out.print("Introduce coordenada X (0-10): ");
            int x = sc.nextInt();
            System.out.print("Introduce coordenada Y (0-10): ");
            int y = sc.nextInt();
            sc.nextLine();

            if (Coordenada.esValida(x, y)) {
                vehiculo.setLocalizacionActual(new Coordenada(x, y));
                vehiculo.setAveriado(false);
                mantenimiento.eliminarVehiculoAsignado(vehiculo);
                System.out.println("Vehículo devuelto correctamente a coordenadas (" + x + ", " + y + ") y marcado como operativo.");
            } else {
                System.out.println("Coordenadas no válidas.");
            }

        } else {
            System.out.print("Nombre de la base: ");
            String nombreBase = sc.nextLine();
            Base base = mantenimiento.getBasePorNombre(nombreBase);

            if (base != null && base.hayHueco() && !base.isAveriado()) {
                base.aparcarVehiculo(vehiculo);
                vehiculo.setLocalizacionActual(base.getUbicacion());
                vehiculo.setAveriado(false);
                mantenimiento.eliminarVehiculoAsignado(vehiculo);
                System.out.println("Vehículo devuelto a base '" + base.getNombre() + "' y marcado como operativo.");
            } else {
                System.out.println("Error: base inválida o sin hueco disponible.");
            }
        }
    }

    /** Perimite buscar la base por su nombre.*/ 
    private Vehiculo buscarVehiculoAsignado(String id) {
        for (Vehiculo v : mantenimiento.getVehiculosAsignados()) {
            if (v.getIdentificador().equals(id)) {
                return v;
            }
        }
        return null;
    }
}

