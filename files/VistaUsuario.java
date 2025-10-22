import java.util.*;
import java.time.*;
import java.util.Comparator;

/**
 * Vista textual para el perfil de un usuario del sistema (estándar o premium).
 * 
 * Esta clase representa la interfaz de interacción para los usuarios registrados
 * en el sistema de movilidad sostenible, permitiendo a los ciudadanos consultar
 * vehículos disponibles, iniciar viajes, informar incidencias, y gestionar su saldo.
 * 
 * Las funcionalidades ofrecidas se adaptan al tipo de usuario:
 * - Los usuarios estándar pueden alquilar vehículos si tienen suficiente saldo y batería.
 * - Los usuarios premium además pueden reservar vehículos con antelación (20 minutos)
 *   y utilizar vehículos con batería por debajo del 20% (hasta el 10%).
 * 
 * Funcionalidades incluidas en el menú:
 *  - Consulta de vehículos disponibles, según tipo y batería.
 *  - Iniciación de viajes (con elección de coordenadas o base).
 *  - Registro de incidencias sobre vehículos o bases (batería baja o avería).
 *  - Visualización del historial personal de viajes.
 *  - Consulta y recarga del saldo disponible.
 *  - Envío de avisos técnicos específicos en los vehículos.
 *  - Búsqueda de la moto más cercana según coordenadas.
 *  - (Premium) Reserva de vehículos por tiempo limitado.
 * 
 * Esta vista opera sobre una instancia de {@code Movilidad} para consultar y modificar
 * el estado del sistema. No usa controladores intermedios, accediendo directamente al modelo.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */

public class VistaUsuario {
    private Movilidad sistema;
    private Usuario usuario;
    private Scanner sc;

    // --------------------- Constructor ---------------------
    
    public VistaUsuario(Movilidad sistema, Usuario usuario) {
        this.sistema = sistema;
        this.usuario = usuario;
        this.sc = new Scanner(System.in);
    }

    /**
     * Muestra el menú principal del usuario.
     * Cada opción se redirige a un método independiente.
     */
    
    public void mostrarMenu() {
        boolean esPremium = usuario instanceof UsuarioPremium;
        int opcion;
        do {
            System.out.println("\n===== Menú del usuario =====");
            System.out.println("===== Bienvenido " + usuario.getNombre() + " =====\n");
            System.out.println("1. Ver vehículos disponibles");
            System.out.println("2. Iniciar viaje");
            System.out.println("3. Informar de una incidencia");
            System.out.println("4. Ver historial de viajes de: " + usuario.getNombre());
            System.out.println("5. Ver saldo y recarga del mismo");
            System.out.println("6. Generar avisos de problemas mécanicos de los vehículos");
            System.out.println("7. Ver cual es la moto más cercana");
            if (esPremium) {
                System.out.println("8. Reservar vehículo (Premium)");
            }
            System.out.println("0. Salir al menú principal");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    verVehiculosDisponibles(esPremium);
                    break;
                case 2:
                    iniciarViaje();
                    break;
                case 3:
                    informarIncidencia();
                    break;
                case 4:
                    verHistorial();
                    break;
                case 5:
                    gestionarSaldo();
                    break;
                case 6:
                    generarAvisoMecanico();
                    break;
                case 7:
                    buscarMotoCercana();
                    break;
                case 8:
                    if (esPremium) reservarVehiculo(esPremium);
                    else System.out.println("Opción no válida.");
                    break;
                case 0:
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    /** Muestra todos los vehículos disponibles para el usuario dependiendo si es usuario estandar y usuario premium (vehiculos entre 10% y 20%). */
    private void verVehiculosDisponibles(boolean esPremium) {
        System.out.println("===== Vehículos disponibles =====\n");
        for (Vehiculo v : sistema.getVehiculos()) {
            if (!v.isAveriado() && !v.isReservado()) {
                double bateria = v.getBateria();
                if ((esPremium && bateria >= 10.0) || (!esPremium && bateria >= 20.0)) {
                    String tipo = v.getClass().getSimpleName();
                    String ubicacion = (v instanceof Moto)
                        ? v.getLocalizacionActual().toString()
                        : Optional.ofNullable(sistema.buscarBasePorVehiculo(v))
                                  .map(Base::getNombre)
                                  .orElse("Base desconocida");
    
                    System.out.println("[" + tipo + "] ID: " + v.getIdentificador() +
                        " | Batería: " + bateria + "%" +
                        " | Ubicación: " + ubicacion);
                }
            }
        }
    }

    /** Nos permite hacer un viaje con el usuario y resgistrarlo en el sistema actualizando la batería del vehículo y el saldo del usuario. */
    private void iniciarViaje() {
        System.out.print("ID del vehículo a usar: ");
        String idViaje = sc.nextLine();
        Vehiculo vehiculo = sistema.buscarVehiculoPorId(idViaje);

        if (vehiculo == null || vehiculo.isAveriado() || vehiculo.isReservado()) {
            System.out.println("Vehículo no disponible.");
            return;
        }

        LocalDateTime inicio = LocalDateTime.now();
        LocalDateTime fin;
        int minutos;
        double consumo;
        double coste;

        if (vehiculo instanceof Moto) {
            System.out.print("Coordenada destino (x y): ");
            int x = sc.nextInt(), y = sc.nextInt(); sc.nextLine();
            Coordenada origen = vehiculo.getLocalizacionActual();
            Coordenada destino = new Coordenada(x, y);

            minutos = (int) Math.ceil(origen.tiempoViajeAMinutos(destino));
            consumo = minutos * ((vehiculo instanceof MotoPequeña) ? 0.4 : 0.25);
            coste = 1.25 + 0.15 * minutos;

            if (vehiculo.getBateria() < consumo || usuario.getSaldo() < coste) {
                System.out.println("Condiciones insuficientes para iniciar el viaje.");
                return;
            }

            fin = inicio.plusMinutes(minutos);
            Viaje viaje = new Viaje(usuario, vehiculo, origen, destino, inicio, fin, coste, false);
            sistema.registrarViaje(viaje);

        } else {
            Base baseInicio = sistema.buscarBasePorVehiculo(vehiculo);
            Coordenada origen = baseInicio.getUbicacion();

            System.out.print("Nombre de la base destino: ");
            Base baseFin = sistema.buscarBasePorNombre(sc.nextLine());

            if (baseFin == null || baseFin.isAveriado() || !baseFin.hayHueco()) {
                System.out.println("Base destino inválida.");
                return;
            }
            
            if (baseInicio.equals(baseFin)) {
                System.out.println("El viaje no puede iniciarse y finalizar en la misma base.");
                return;
            }

            Coordenada destino = baseFin.getUbicacion();
            minutos = (int) Math.ceil(origen.tiempoViajeAMinutos(destino));
            consumo = minutos * (vehiculo instanceof Bicicleta ? 1.0 : 0.5);
            coste = 1.25 + 0.15 * minutos;

            if (vehiculo.getBateria() < consumo || usuario.getSaldo() < coste) {
                System.out.println("Condiciones insuficientes para iniciar el viaje.");
                return;
            }

            fin = inicio.plusMinutes(minutos);
            Viaje viaje = new Viaje(usuario, vehiculo, baseInicio, baseFin, inicio, fin, coste, false);
            sistema.registrarViaje(viaje);

            // Retirar de base de origen y aparcar en la nueva base
            baseInicio.retirarVehiculo(vehiculo);
            baseFin.aparcarVehiculo(vehiculo);
        }

        // Estado final del viaje
        vehiculo.setUsuarioActual(usuario);
        vehiculo.setInicioAlquiler(inicio);
        vehiculo.setBateria(vehiculo.getBateria() - consumo);
        usuario.setSaldo(usuario.getSaldo() - coste);
        System.out.printf("Viaje registrado con éxito. Se ha descontado %.2f € y %.1f%% de batería.\n", coste, consumo);
    }


    /** Nos permite informar sobre una incidencia de una base o vehículo. */
    private void informarIncidencia() {
        System.out.print("ID del vehículo o nombre de la base: ");
        String idInc = sc.nextLine();
        Vehiculo veh = sistema.buscarVehiculoPorId(idInc);
        Base base = sistema.buscarBasePorNombre(idInc);
        if (veh != null) {
            System.out.print("¿Tipo de incidencia (bateria/averia)? ");
            String tipo = sc.nextLine().toLowerCase();
            String descripcion = tipo.equals("bateria") ? "Batería agotada" : "";
            if (tipo.equals("averia")) {
                System.out.print("Descripción de la avería: ");
                descripcion = sc.nextLine();
            }
            veh.setAveriado(true);
            sistema.registrarIncidencia(new Incidencia(veh, usuario, descripcion, tipo.equals("bateria") ? "Batería baja" : "Avería"));
            System.out.println("Incidencia registrada.");
        } else if (base != null) {
            System.out.print("Descripción de la avería en la base: ");
            String descripcion = sc.nextLine();
            base.setAveriado(true);
            sistema.registrarIncidencia(new Incidencia(base, usuario, descripcion, "Avería"));
            System.out.println("Incidencia registrada.");
        } else {
            System.out.println("Elemento no encontrado.");
        }
    }
    
    /** Nos muestra el historial de viajes del usuario en cuestión. */
    private void verHistorial() {
        ArrayList<Viaje> historial = usuario.getHistorialViajes();
        if (historial.isEmpty()) {
            System.out.println("No has realizado ningún viaje aún.");
        } else {
            for (Viaje v : historial) System.out.println(v);
        }
    }

    /** Nos muestra el saldo del usuario y nos permite recargarlo si quiere el usuario. */
    private void gestionarSaldo() {
        System.out.println("Saldo disponible: " + usuario.getSaldo() + " €");
        System.out.print("¿Quiere recargar el saldo? (si/no): ");
        if (sc.nextLine().equalsIgnoreCase("si")) {
            System.out.print("Importe a recargar: ");
            double cantidad = sc.nextDouble(); sc.nextLine();
            usuario.setSaldo(usuario.getSaldo() + cantidad);
            System.out.println("Saldo actualizado: " + usuario.getSaldo() + " €");
        }
    }

    /** Esta función nos genera una aviso de incidencia o problema del vehículo en cuestión para que sea gestionado por el administrador que asigne al mecánico. */    
    private void generarAvisoMecanico() {
        System.out.print("ID del vehículo con problemas: ");
        String id = sc.nextLine();
        Vehiculo v = sistema.buscarVehiculoPorId(id);
        if (v == null) {
            System.out.println("Vehículo no encontrado.");
        }
    
        System.out.println("Seleccione tipo de problema:");
        System.out.println("1. Frenos defectuosos");
        System.out.println("2. Ruidos en motor");
        System.out.println("3. Luces rotas");
        System.out.println("4. Suspensión");
        System.out.println("5. Otro");
        System.out.println("Introduzca una opción: ");                
        int problema = sc.nextInt();
        sc.nextLine(); // limpiar buffer
        String desc = "";
    
        switch (problema) {
            case 1:
                desc = "Frenos defectuosos";
                break;
            case 2:
                desc = "Ruidos en el motor";
                break;
            case 3:
                desc = "Luces no funcionan";
                break;
            case 4:
                desc = "Problemas con la suspensión";
                break;
            case 5:
                System.out.print("Describa el problema: ");
                desc = sc.nextLine();
                break;
            default:
                System.out.println("Opción no válida.");
                break;
        }
    
        v.setAveriado(true);
        sistema.registrarIncidencia(new Incidencia(v, usuario, desc, "Avería"));
        System.out.println("Aviso registrado.");
    }

    /** Le permite al usuario ver la moto más cercana indicando las coordenadas en las que se encuentra.*/    
    private void buscarMotoCercana() {
        System.out.print("Introduce tu coordenada X (0-10): ");
        int x = sc.nextInt();
        System.out.print("Introduce tu coordenada Y (0-10): ");
        int y = sc.nextInt(); sc.nextLine();
        Coordenada ubicacion = new Coordenada(x, y);
        Vehiculo moto = sistema.getVehiculos().stream()
                .filter(vehiculo1 -> vehiculo1 instanceof Moto && vehiculo1.estaDisponible(usuario))
                .min(Comparator.comparingDouble(vehiculo1 -> vehiculo1.getLocalizacionActual().distanciaA(ubicacion)))
                .orElse(null);
        if (moto != null) System.out.println("Moto más cercana: " + moto);
        else System.out.println("No hay motos disponibles.");
    }

    /** Le permite al usuario premium resevar un vehículo durante 20 minutos y ser invisible para todos los usuarios estándar.*/    
    private void reservarVehiculo(boolean esPremium) {
        if (esPremium) {
            System.out.print("ID del vehículo a reservar: ");
            String idRes = sc.nextLine();
            Vehiculo vehRes = sistema.buscarVehiculoPorId(idRes);
            if (vehRes != null && !vehRes.isReservado()) {
                 vehRes.setReservado(true);
                vehRes.setUsuarioReserva(usuario);
                vehRes.setHoraReserva(LocalDateTime.now());
                ((UsuarioPremium) usuario).setVehiculoReservado(vehRes);
                System.out.println("Vehículo reservado por 20 minutos.");
            } else {
                System.out.println("No se pudo reservar el vehículo.");
            }
        } else {
            System.out.println("Opción no válida.");
        }
    }

}
