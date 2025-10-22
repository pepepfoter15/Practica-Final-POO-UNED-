import java.util.Scanner;
import java.time.LocalDateTime;

/**
 * Clase principal del sistema de movilidad sostenible.
 * 
 * Esta clase contiene el método `main`, que actúa como punto de entrada al programa.
 * Su responsabilidad es:
 * 
 * - Inicializar el sistema de movilidad y los controladores principales.
 * - Cargar datos de prueba (bases, usuarios, trabajadores, vehículos, viajes).
 * - Mostrar un menú de acceso según tipo de rol (usuario, administrador, mecánico, mantenimiento).
 * - Delegar el flujo del sistema a la vista correspondiente según autenticación.
 * 
 * Es el núcleo que orquesta la ejecución y permite iniciar la aplicación.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public class ControladorPrincipal {

    /**
     * Procedimiento principal que lanza la aplicación y controla el menú de acceso.
     * 
     * @param args Argumentos de línea de comandos (no se utilizan).
     */
    public static void main(String[] args) {
        Movilidad sistema = new Movilidad();
        ControladorPersonas ctrlPersonas = new ControladorPersonas(sistema);
        ControladorTarificador ctrlTarificador = new ControladorTarificador(sistema);
        ControladorTaller ctrlTaller = new ControladorTaller(sistema);

        cargarDatosIniciales(sistema, ctrlPersonas, ctrlTarificador);

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===============================");
            System.out.println(" SISTEMA DE MOVILIDAD SOSTENIBLE ");
            System.out.println("===============================");
            System.out.println("1. Acceder como usuario");
            System.out.println("2. Acceder como administrador");
            System.out.println("3. Acceder como mecánico");
            System.out.println("4. Acceder como mantenimiento");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    accederComoUsuario(sc, ctrlPersonas, sistema);
                    break;
                case 2:
                    accederComoAdministrador(sc, ctrlPersonas, ctrlTarificador, ctrlTaller, sistema);
                    break;
                case 3:
                    accederComoMecanico(sc, ctrlPersonas, ctrlTaller);
                    break;
                case 4:
                    accederComoMantenimiento(sc, ctrlPersonas);
                    break;
                case 0:
                    System.out.println("Cerrando el sistema...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);

        sc.close();
    }

    // ---------------- Accesos por rol ----------------

    /**
     * Permite el acceso al sistema como usuario (estándar o premium).
     * 
     * @param sc Scanner para entrada de datos.
     * @param ctrlPersonas Controlador de personas (para localizar usuarios).
     * @param sistema Sistema principal de movilidad.
     */
    private static void accederComoUsuario(Scanner sc, ControladorPersonas ctrlPersonas, Movilidad sistema) {
        System.out.print("DNI del usuario: ");
        String dniUsuario = sc.nextLine();
        Usuario usuario = ctrlPersonas.buscarUsuarioPorDni(dniUsuario);
        if (usuario != null) {
            VistaUsuario vistaUsuario = new VistaUsuario(sistema, usuario);
            vistaUsuario.mostrarMenu();
        } else {
            System.out.println("Usuario no encontrado.");
        }
    }

    /**
     * Permite el acceso al sistema como administrador.
     * 
     * @param sc Scanner para entrada de datos.
     * @param ctrlPersonas Controlador de personas.
     * @param ctrlTarificador Controlador de tarifas.
     * @param ctrlTaller Controlador de taller.
     * @param sistema Sistema principal de movilidad.
     */
    private static void accederComoAdministrador(Scanner sc, ControladorPersonas ctrlPersonas, ControladorTarificador ctrlTarificador, ControladorTaller ctrlTaller, Movilidad sistema) {
        System.out.print("DNI del administrador: ");
        String dniAdmin = sc.nextLine();
        Trabajador admin = ctrlPersonas.buscarTrabajadorPorDni(dniAdmin);
        if (admin instanceof Administrador) {
            VistaAdministrador vistaAdmin = new VistaAdministrador(ctrlPersonas, ctrlTarificador, ctrlTaller, sistema);
            vistaAdmin.mostrarMenu();
        } else {
            System.out.println("Acceso denegado. El DNI no corresponde al administrador.");
        }
    }

    /**
     * Permite el acceso al sistema como mecánico.
     * 
     * @param sc Scanner para entrada de datos.
     * @param ctrlPersonas Controlador de personas.
     * @param ctrlTaller Controlador de reparaciones.
     */
    private static void accederComoMecanico(Scanner sc, ControladorPersonas ctrlPersonas, ControladorTaller ctrlTaller) {
        System.out.print("DNI del mecánico: ");
        String dniMec = sc.nextLine();
        Trabajador trabMec = ctrlPersonas.buscarTrabajadorPorDni(dniMec);
        if (trabMec instanceof Mecanico) {
            VistaMecanico vistaMecanico = new VistaMecanico((Mecanico) trabMec, ctrlTaller, ctrlPersonas);
            vistaMecanico.mostrarMenu();
        } else {
            System.out.println("El DNI no corresponde a un mecánico.");
        }
    }

    /**
     * Permite el acceso al sistema como encargado de mantenimiento.
     * 
     * @param sc Scanner para entrada de datos.
     * @param ctrlPersonas Controlador de personas.
     */
    private static void accederComoMantenimiento(Scanner sc, ControladorPersonas ctrlPersonas) {
        System.out.print("DNI del encargado de mantenimiento: ");
        String dniMant = sc.nextLine();
        Trabajador trabMant = ctrlPersonas.buscarTrabajadorPorDni(dniMant);
        if (trabMant instanceof Mantenimiento) {
            VistaMantenimiento vistaMantenimiento = new VistaMantenimiento((Mantenimiento) trabMant);
            vistaMantenimiento.mostrarMenu();
        } else {
            System.out.println("El DNI no corresponde a un encargado de mantenimiento.");
        }
    }

    // ---------------- Creación de viajes ----------------

    /**
     * Crea un viaje entre dos bases, usado por bicicletas o patinetes.
     */
    private static Viaje crearViajeBase(Base origenBase, Base destinoBase, Usuario usuario, Vehiculo vehiculo, LocalDateTime inicio, ControladorTarificador tarificador) {
        Coordenada origen = origenBase.getUbicacion();
        Coordenada destino = destinoBase.getUbicacion();
        int minutos = (int) Math.ceil(origen.tiempoViajeAMinutos(destino));
        LocalDateTime fin = inicio.plusMinutes(minutos);
        double coste = 1.25 + tarificador.calcularCoste(usuario, vehiculo.getClass(), minutos);
        return new Viaje(usuario, vehiculo, origenBase, destinoBase, inicio, fin, coste, false);
    }

    /**
     * Crea un viaje entre coordenadas, usado por motos.
     */
    private static Viaje crearViajeCoords(Coordenada origen, Coordenada destino, Usuario usuario, Vehiculo vehiculo, LocalDateTime inicio, ControladorTarificador tarificador) {
        int minutos = (int) Math.ceil(origen.tiempoViajeAMinutos(destino));
        LocalDateTime fin = inicio.plusMinutes(minutos);
        double coste = 1.25 + tarificador.calcularCoste(usuario, vehiculo.getClass(), minutos);
        return new Viaje(usuario, vehiculo, origen, destino, inicio, fin, coste, false);
    }

    // ---------------- Carga de datos iniciales ----------------

    /**
     * Carga datos iniciales de prueba en el sistema (bases, vehículos, personas, viajes).
     * 
     * @param sistema Sistema de movilidad.
     * @param ctrlPersonas Controlador de personas.
     * @param tarificador Controlador de tarifas.
     */
    private static void cargarDatosIniciales(Movilidad sistema, ControladorPersonas ctrlPersonas, ControladorTarificador tarificador) {
        Base base1 = new Base("Centro", 5, new Coordenada(1, 1));
        Base base2 = new Base("Universidad", 10, new Coordenada(2, 2));
        Base base3 = new Base("Periferia", 5, new Coordenada(9, 2));
        Base base4 = new Base("Parque", 5, new Coordenada(4, 5));
        sistema.registrarBase(base1);
        sistema.registrarBase(base2);
        sistema.registrarBase(base3);
        sistema.registrarBase(base4);
    
        // Vehículos
        Vehiculo bici1 = new Bicicleta("BIC001", 100.0, base1.getUbicacion(), base1);
        Vehiculo bici2 = new Bicicleta("BIC002", 20.0, base2.getUbicacion(), base2);
        Vehiculo patinete1 = new Patinete("PAT001", 80.0, base3.getUbicacion(), base3);
        Vehiculo patinete2 = new Patinete("PAT002", 50.0, base4.getUbicacion(), base4);
        Vehiculo motoG1 = new MotoGrande("MOTG01", 90.0, new Coordenada(5, 5));
        Vehiculo motoG2 = new MotoGrande("MOTG02", 30.0, new Coordenada(8, 8));
        Vehiculo motoP1 = new MotoPequeña("MOTP01", 60.0, new Coordenada(1, 6));
        Vehiculo motoP2 = new MotoPequeña("MOTP02", 70.0, new Coordenada(0, 0));
    
        sistema.registrarVehiculo(bici1);
        sistema.registrarVehiculo(bici2);
        sistema.registrarVehiculo(patinete1);
        sistema.registrarVehiculo(patinete2);
        sistema.registrarVehiculo(motoG1);
        sistema.registrarVehiculo(motoG2);
        sistema.registrarVehiculo(motoP1);
        sistema.registrarVehiculo(motoP2);
    
        base1.aparcarVehiculo(bici1);
        base2.aparcarVehiculo(bici2);
        base3.aparcarVehiculo(patinete1);
        base4.aparcarVehiculo(patinete2);
    
        // Usuarios
        Usuario usuario1 = new Usuario("Juan Rodríguez", "11111111A", "juanrodriguez@gmail.com", "600111111", 50.0, false);
        Usuario usuario2 = new Usuario("María Campoamor", "22222222B", "mariacampoamor@hotmail.com", "600222222", 180.0, false);
        Usuario usuario3 = new UsuarioPremium("Laura Martinez", "33333333C", "lauramartinez@gmail.com", "700333333", 100.0);
        Usuario usuario4 = new UsuarioPremium("Juan Jesus Sillero", "44444444D", "juanjesussillero@zoho.com", "600444444", 80.0);
    
        sistema.registrarUsuario(usuario1);
        sistema.registrarUsuario(usuario2);
        sistema.registrarUsuario(usuario3);
        sistema.registrarUsuario(usuario4);
    
        // Trabajadores
        sistema.registrarTrabajador(new Mecanico("Marta Lugo", "55555555E", "martalugo@gmail.com", "600555555"));
        sistema.registrarTrabajador(new Mecanico("Ruben Estévez", "66666666F", "rubenestevez@gmail.com", "600666666"));
        sistema.registrarTrabajador(new Mantenimiento("Carlos Torres", "77777777G", "carlostorres@icloud.com", "600777777",sistema));
        sistema.registrarTrabajador(new Mantenimiento("Marina Fernandez", "88888888H", "marinafernandez@hotmail.com", "600888888",sistema));
        sistema.registrarTrabajador(new Administrador("Jose Carlos Rodríguez", "49165225B", "pepepfoter15@gmail.com", "675867535"));
    
        LocalDateTime ahora = LocalDateTime.now();
    
        for (int i = 0; i < 15; i++) {
            LocalDateTime inicio = ahora.minusDays(5).minusHours(i);
            sistema.registrarViaje(crearViajeBase(base1, base2, usuario1, bici1, inicio, tarificador));
        }
    
        for (int i = 0; i < 10; i++) {
            LocalDateTime inicio = ahora.minusMonths(1).minusDays(i);
            sistema.registrarViaje(crearViajeBase(base3, base4, usuario1, patinete1, inicio, tarificador));
        }
    
        for (int i = 0; i < 5; i++) {
            LocalDateTime inicio = ahora.minusMonths(2).minusDays(i);
            sistema.registrarViaje(crearViajeBase(base2, base1, usuario1, bici2, inicio, tarificador));
        }
    
        LocalDateTime inicioMoto = ahora.minusDays(15);
        sistema.registrarViaje(crearViajeCoords(new Coordenada(0, 0), new Coordenada(2, 2), usuario1, motoP2, inicioMoto, tarificador));
    
        for (int i = 5; i < 10; i++) {
            LocalDateTime inicio = ahora.minusMonths(2).minusDays(i);
            sistema.registrarViaje(crearViajeBase(base4, base3, usuario1, patinete2, inicio, tarificador));
        }
    
        for (int i = 10; i < 15; i++) {
            LocalDateTime inicio = ahora.minusMonths(1).withDayOfMonth(15).minusDays(i);
            sistema.registrarViaje(crearViajeBase(base1, base2, usuario1, bici1, inicio, tarificador));
        }
    
        for (int i = 0; i < 10; i++) {
            LocalDateTime inicio = ahora.minusMonths(3).withDayOfMonth(10).minusDays(i);
            sistema.registrarViaje(crearViajeBase(base1, base3, usuario1, patinete1, inicio, tarificador));
        }
    
        sistema.registrarViaje(crearViajeBase(base4, base3, usuario2, patinete2, ahora.minusMonths(5), tarificador));
        sistema.registrarViaje(crearViajeBase(base2, base1, usuario2, bici2, ahora.minusMonths(4), tarificador));
        sistema.registrarViaje(crearViajeCoords(new Coordenada(1, 1), new Coordenada(2, 2), usuario2, motoP1, ahora.minusMonths(3), tarificador));
        sistema.registrarViaje(crearViajeBase(base3, base2, usuario2, patinete1, ahora.minusMonths(2), tarificador));
        sistema.registrarViaje(crearViajeBase(base1, base4, usuario2, bici1, ahora.minusMonths(1), tarificador));
        sistema.registrarViaje(crearViajeCoords(new Coordenada(2, 2), new Coordenada(3, 3), usuario2, motoG1, ahora.minusDays(10), tarificador));
    }
}