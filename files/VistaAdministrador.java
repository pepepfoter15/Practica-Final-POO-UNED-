import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Vista textual para el rol de Administrador del sistema de movilidad sostenible.
 * 
 * Esta clase permite a los administradores acceder a todas las funcionalidades críticas 
 * para la gestión del sistema, incluyendo usuarios, vehículos, bases, reparaciones, tarifas 
 * y estadísticas. Representa el punto central de interacción para el rol con mayor autoridad.
 * 
 * La clase se apoya en cuatro componentes principales:
 * - {@link ControladorPersonas}: para registrar, eliminar o modificar usuarios y trabajadores.
 * - {@link ControladorTarificador}: para consultar o ajustar tarifas y descuentos.
 * - {@link ControladorTaller}: para gestionar reparaciones de vehículos o bases.
 * - {@link Movilidad}: como modelo principal que contiene todos los datos del sistema.
 * 
 * Implementa un menú textual interactivo que ofrece al administrador un acceso secuencial 
 * a las siguientes operaciones:
 * 
 * - Alta de nuevos usuarios y trabajadores.
 * - Baja de personas existentes.
 * - Modificación de datos personales.
 * - Consulta del estado de batería de todos los vehículos del sistema.
 * - Visualización de incidencias reportadas por los usuarios (fallos mecánicos).
 * - Revisión del estado de ocupación, averías y vehículos de cada base.
 * - Asignación de vehículos y bases averiados a personal de mantenimiento o mecánicos.
 * - Consulta de todos los usuarios y trabajadores registrados en el sistema.
 * - Visualización del historial de uso de vehículos por parte de los usuarios.
 * - Consulta de vehículos en uso en un instante o en un periodo de tiempo determinado.
 * - Gestión de la flota (añadir, modificar o eliminar vehículos).
 * - Consulta de estadísticas de demanda por base.
 * - Evaluación y promoción de usuarios a premium si cumplen los criterios establecidos.
 * 
 * La autenticación del administrador se asume realizada previamente en el flujo del sistema.
 * Este menú se ejecuta en bucle hasta que el usuario decide salir al menú principal.
 * 
 * Esta clase permite un control total sobre el sistema y actúa como interfaz entre el administrador
 * y los servicios de dominio del sistema de movilidad.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */

public class VistaAdministrador {

    private ControladorPersonas ctrlPersonas;
    private ControladorTarificador ctrlTarificador;
    private ControladorTaller ctrlTaller;
    private Scanner sc;
    private Movilidad sistema;

    // --------------------- Constructor ---------------------
    public VistaAdministrador(ControladorPersonas ctrlPersonas, ControladorTarificador ctrlTarificador, ControladorTaller ctrlTaller, Movilidad sistema) {
        this.ctrlPersonas = ctrlPersonas;
        this.ctrlTarificador = ctrlTarificador;
        this.ctrlTaller = ctrlTaller;
        this.sistema = sistema;
        this.sc = new Scanner(System.in);
    }

    /**
     * Muestra el menú principal del administrador.
     * Cada opción se redirige a un método independiente.
     */
    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("\n====== Menú de Administrador ======");
            System.out.println("1. Alta de nuevo usuario o trabajador");
            System.out.println("2. Baja de un usuario existente");
            System.out.println("3. Modificación de persona existente");
            System.out.println("4. Ver el estado de batería de todos los vehículos");
            System.out.println("5. Ver avisos de problemas mécanicos en los vehículos");
            System.out.println("6. Ver el estado de las bases");
            System.out.println("7. Asignación de vehículos y bases averiados");
            System.out.println("8. Ver todas las personas registradas del sistema");
            System.out.println("9. Ver utilización de los vehículos por parte de los usuarios");
            System.out.println("10. Ver listados de vehículos en uso en un momento/periodo determinado");
            System.out.println("11. Actualización de vehículos de la flota (alta, baja o modificación)");
            System.out.println("12. Ver estadísticas de demanda entre las diferentes bases");
            System.out.println("13. Ver usuarios que deberían ser promocionados a premium y promoción de los mismos");
            System.out.println("0. Salir al menú principal");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    altaPersona();
                    break;
                case 2:
                    bajaPersona();
                    break;
                case 3:
                    modificarPersona();
                    break;
                case 4:
                    mostrarEstadoBateria();
                    break;
                case 5:
                    mostrarAveriasVehiculos();
                    break;
                case 6:
                    mostrarEstadoBases();
                    break;
                case 7:
                    asignarElementosAveriados();
                    break;
                case 8:
                    mostrarPersonasRegistradas();
                    break;
                case 9:
                    mostrarUtilizacionVehiculos();
                    break;
                case 10:
                    mostrarVehiculosEnUso();
                    break;
                case 11:
                    gestionarFlota();
                    break;
                case 12:
                    mostrarEstadisticasBases();
                    break;
                case 13:
                    promocionarUsuariosPremium();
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

    
    /** Estas 3 funciones nos sirven para comprobar si cumplen el formato del DNI, correo y número de teléfono. Además, de que no se puede incluir un saldo negativo. */
    private String pedirDNI() {
        String dni;
        do {
            System.out.print("DNI: ");
            dni = sc.nextLine();
            if (!Persona.validarDNI(dni)) {
                System.out.println("DNI inválido. Debe tener 8 cifras y una letra (ej: 12345678Z).");
            }
        } while (!Persona.validarDNI(dni));
        return dni;
    }

    private String pedirCorreo() {
        String correo;
        do {
            System.out.print("Correo: ");
            correo = sc.nextLine();
            if (!Persona.validarCorreo(correo)) {
                System.out.println("Correo inválido. Formato ejemplo@dominio.com");
            }
        } while (!Persona.validarCorreo(correo));
        return correo;
    }

    private String pedirTelefono() {
        String telefono;
        do {
            System.out.print("Teléfono: ");
            telefono = sc.nextLine();
            if (!Persona.validarTelefono(telefono)) {
                System.out.println("Teléfono inválido. Debe empezar por 6 o 7 y tener 9 cifras.");
            }
        } while (!Persona.validarTelefono(telefono));
        return telefono;
    }
    
    private double pedirSaldo() {
        double saldo = -1;
        boolean valido = false;

        while (!valido) {
            try {
                System.out.print("Saldo: ");
                saldo = Double.parseDouble(sc.nextLine());

                if (!Persona.validarSaldo(saldo)) {
                    System.out.println("Saldo inválido. Debe ser un número mayor o igual a 0.");
                } else {
                    valido = true;
                }

            } catch (NumberFormatException e) {
                System.out.println("Formato incorrecto. Introduce un número válido.");
            }
        }
        return saldo;
    }

    /** Función auxiliar que nos sirve para comprobar el formato del ID de los vehículos */
    public static boolean validarIDVehiculo(String tipo, String id) {
        tipo = tipo.toLowerCase();
        switch (tipo) {
            case "bicicleta":
                return id.matches("BIC\\d{3}");
            case "patinete":
                return id.matches("PAT\\d{3}");
            case "motog":
                return id.matches("MOTG\\d{2}");
            case "motop":
                return id.matches("MOTP\\d{2}");
            default:
                return false;
        }
    }

    /** Da de alta a una persona nueva en el sistema con los datos respectivos. */
    private void altaPersona() {
        System.out.print("¿Qué tipo de persona desea registrar? (usuario/premium/mecanico/mantenimiento): ");
        String tipo = sc.nextLine().toLowerCase();
    
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        String dni = pedirDNI();
        String correo = pedirCorreo();
        String telefono = pedirTelefono();
        double saldo = pedirSaldo();
        double saldoP = pedirSaldo();
    
        try {
            switch (tipo) {
                case "usuario":
                    sistema.registrarUsuario(new Usuario(nombre, dni, correo, telefono, saldo, false));
                    System.out.println("Usuario registrado correctamente.");
                    break;
                case "premium":
                    sistema.registrarUsuario(new UsuarioPremium(nombre, dni, correo, telefono, saldoP));
                    System.out.println("Usuario premium registrado correctamente.");
                    break;
                case "mecanico":
                    sistema.registrarTrabajador(new Mecanico(nombre, dni, correo, telefono));
                    System.out.println("Mecánico registrado correctamente.");
                    break;
                case "mantenimiento":
                    sistema.registrarTrabajador(new Mantenimiento(nombre, dni, correo, telefono, sistema));
                    System.out.println("Encargado de mantenimiento registrado correctamente.");
                    break;
                default:
                    System.out.println("Tipo no válido. Intente de nuevo.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error al registrar la persona: " + e.getMessage());
        }
    }

    /** Elimina del sistema a una persona registrada (usuario o trabajador) por su DNI. */
    private void bajaPersona() {
        System.out.print("DNI de la persona a eliminar: ");
        String dniEliminar = sc.nextLine();

        Usuario usuarioEliminar = ctrlPersonas.buscarUsuarioPorDni(dniEliminar);
        if (usuarioEliminar != null) {
            sistema.eliminarUsuario(dniEliminar);
            System.out.println("Usuario eliminado correctamente.");
        } else {
            Trabajador trabajadorEliminar = ctrlPersonas.buscarTrabajadorPorDni(dniEliminar);
            if (trabajadorEliminar != null) {
                sistema.eliminarTrabajador(dniEliminar);
                System.out.println("Trabajador eliminado correctamente.");
            } else {
                System.out.println("No se encontró ninguna persona registrada con ese DNI.");
            }
        }
    }

    /** Permite modificar los datos personales de un usuario o trabajador. */
    private void modificarPersona() {
        System.out.print("DNI de la persona a modificar: ");
        String dniModificar = sc.nextLine();
    
        Usuario usuarioAModificar = ctrlPersonas.buscarUsuarioPorDni(dniModificar);
        Trabajador trabajadorAModificar = ctrlPersonas.buscarTrabajadorPorDni(dniModificar);
    
        if (usuarioAModificar != null) {
            System.out.println("Modificando datos del usuario:");
        
            System.out.print("Nuevo nombre (" + usuarioAModificar.getNombre() + "): ");
            String nuevoNombre = sc.nextLine();
        
            String nuevoCorreo = pedirCorreo();
            System.out.println("Nuevo correo: " + nuevoCorreo);

            String nuevoTelefono = pedirTelefono();
            System.out.println("Nuevo teléfono: " + nuevoTelefono);
        
            System.out.println("Nuevo saldo (" + usuarioAModificar.getSaldo() + "):");
            double nuevoSaldo = pedirSaldo();
        
            usuarioAModificar.setNombre(nuevoNombre);
            usuarioAModificar.setCorreo(nuevoCorreo);
            usuarioAModificar.setTelefono(nuevoTelefono);
            usuarioAModificar.setSaldo(nuevoSaldo);
        
            System.out.println("Usuario actualizado correctamente.");
        
        } else if (trabajadorAModificar != null) {
            System.out.println("Modificando datos del trabajador:");
        
            System.out.print("Nuevo nombre (" + trabajadorAModificar.getNombre() + "): ");
            String nuevoNombre = sc.nextLine();
            
            String nuevoCorreo = pedirCorreo();
            System.out.println("Nuevo correo: " + nuevoCorreo);

            String nuevoTelefono = pedirTelefono();
            System.out.println("Nuevo teléfono: " + nuevoTelefono);  
            
            trabajadorAModificar.setNombre(nuevoNombre);
            trabajadorAModificar.setCorreo(nuevoCorreo);
            trabajadorAModificar.setTelefono(nuevoTelefono);
        
            System.out.println("Trabajador actualizado correctamente.");
        } else {
            System.out.println("No se encontró ninguna persona con ese DNI.");
        }
    }

    /** Nos muestra información sobre todo los vehículos y su batería. */
    private void mostrarEstadoBateria() {
        System.out.println("\n===== Estado de batería de todos los vehículos =====\n");
                
        for (Vehiculo v : sistema.getVehiculos()) {
            String tipoVehiculo = v.getClass().getSimpleName();
            String estado = v.estaOperativo() ? "Operativo" : "Averiado";
            String ubicacion = v.getLocalizacionActual() != null ? v.getLocalizacionActual().toString() : "Sin ubicación";            
            String infoBase = "";
            if (!(v instanceof Moto)) {
                Base base = sistema.buscarBasePorVehiculo(v); 
                if (base != null) {
                    infoBase = " (Base: " + base.getNombre() + ")";
                }
            }
                
            System.out.println("[" + tipoVehiculo + "] ID: " + v.getIdentificador() +
                                " | Batería: " + v.getBateria() + "%" +
                                " | Estado: " + estado +
                                " | Ubicación: " + ubicacion + infoBase);
        }
    }

    /** Nos muestra las averías que hay disponibles en nuestro sistama de los vehículos existentes. */
    private void mostrarAveriasVehiculos() {
        System.out.println("\n===== Avisos de problemas mecánicos en los vehículos =====\n");

        ArrayList<Incidencia> todas = sistema.getIncidencias();
        boolean hayAverias = false;

        for (Incidencia i : todas) {
            if (i.getElementoAfectado() instanceof Vehiculo && i.getTipo().equalsIgnoreCase("Avería")) {
                String asignadoTxt;
                if (i.getAsignadoA() != null) {
                    asignadoTxt = " | Asignado a: " + i.getAsignadoA().getNombre() + " (DNI: " + i.getAsignadoA().getDni() + ")";
                } else {
                    asignadoTxt = " | Asignado a: Pendiente de asignación";
                }

                System.out.println(i.toString() + asignadoTxt);
                hayAverias = true;
            }

            if (i.getTipo().equalsIgnoreCase("Batería baja")) {
                String asignadoTxt;
                if (i.getAsignadoA() != null) {
                    asignadoTxt = " | Asignado a: " + i.getAsignadoA().getNombre() +
                                  " (DNI: " + i.getAsignadoA().getDni() + ")";
                } else {
                    asignadoTxt = " | Asignado a: Pendiente de asignación";
                }
                    System.out.println(i.toString() + asignadoTxt);
                    hayAverias = true;
            }
        }

        if (!hayAverias) {
            System.out.println("No hay averías en vehículos actualmente.");
        }
    }

    /** Nos muestra el estado de las bases de nuestro sistema y información adicional sobre ellas como el estado, ubicación o los vehículos aparcados. */
    private void mostrarEstadoBases() {
        System.out.println("\n===== Estado de las bases de bicicletas y patinetes =====\n");
                
        for (Base b : sistema.getBases()) {
            int ocupados = b.getVehiculosAparcados().size();
            int libres = b.getCapacidad() - ocupados;
            boolean averiada = b.isAveriado();
                
            System.out.println("\nBase: " + b.getNombre());
            System.out.println("  - Ubicación: " + b.getUbicacion());
            System.out.println("  - Vehículos aparcados: " + ocupados);
            System.out.println("  - Huecos libres: " + libres);
            System.out.println("  - Estado: " + (averiada ? "Averiada" : "Operativa"));
        }
    }

    /** Nos permite la asignación de los diferentes vehículos y bases en reparación a nuestros mecánicos y empleados de mantenimiento.*/
    private void asignarElementosAveriados() {
        ArrayList<Incidencia> incidencias = sistema.getIncidencias();
        ArrayList<Incidencia> incidenciasVehiculos = new ArrayList<>();
        ArrayList<Incidencia> incidenciasBases = new ArrayList<>();
    
        for (Incidencia i : incidencias) {
            if (i.getElementoAfectado() instanceof Vehiculo) {
                incidenciasVehiculos.add(i);
            } else if (i.getElementoAfectado() instanceof Base && i.getTipo().equalsIgnoreCase("Avería")) {
                incidenciasBases.add(i);
            }
        }
    
        System.out.println("\n=== Elementos averiados ===");
    
        if (incidenciasVehiculos.isEmpty() && incidenciasBases.isEmpty()) {
            System.out.println("No hay vehículos ni bases averiados para asignar.");
            return;
        }
    
        if (!incidenciasVehiculos.isEmpty()) {
            System.out.println("\nVehículos averiados:");
            for (Incidencia i : incidenciasVehiculos) {
                Vehiculo v = (Vehiculo) i.getElementoAfectado();
                Trabajador asignado = i.getAsignadoA();
                String textoAsignado = (asignado != null)
                    ? asignado.getNombre() + " (DNI: " + asignado.getDni() + ")"
                    : "Pendiente de asignación";
    
                System.out.println(" - ID: " + v.getIdentificador() +
                                   " | Tipo: " + v.getClass().getSimpleName() +
                                   " | Ubicación: " + v.getLocalizacionActual() +
                                   " | Reportado por: " + i.getUsuarioReportador().getNombre() +
                                   " | Descripción: " + i.getDescripcion() +
                                   " | Asignado a: " + textoAsignado);
            }
        }
    
        if (!incidenciasBases.isEmpty()) {
            System.out.println("\nBases averiadas:");
            for (Incidencia i : incidenciasBases) {
                Base b = (Base) i.getElementoAfectado();
                Trabajador asignado = i.getAsignadoA();
                String textoAsignado = (asignado != null)
                    ? asignado.getNombre() + " (DNI: " + asignado.getDni() + ")"
                    : "Pendiente de asignación";
    
                System.out.println(" - Nombre: " + b.getNombre() +
                                   " | Ubicación: " + b.getUbicacion() +
                                   " | Reportado por: " + i.getUsuarioReportador().getNombre() +
                                   " | Descripción: " + i.getDescripcion() +
                                   " | Asignado a: " + textoAsignado);
            }
        }
    
        System.out.print("\n¿Desea asignar un vehículo o una base? (vehiculo/base): ");
        String tipoAsignacion = sc.nextLine().toLowerCase();
    
        if (tipoAsignacion.equals("vehiculo")) {
            System.out.print("ID del vehículo a asignar: ");
            String idVehiculo = sc.nextLine();
            Vehiculo vehiculo = sistema.buscarVehiculoPorId(idVehiculo);
    
            if (vehiculo == null || !vehiculo.isAveriado()) {
                System.out.println("El vehículo no existe o no está averiado.");
            }
    
            System.out.println("\n=== Trabajadores disponibles (Mecánicos y Mantenimiento) ===");
            for (Trabajador t : ctrlPersonas.obtenerTrabajadores()) {
                if (t instanceof Mecanico || t instanceof Mantenimiento) {
                    System.out.println("  - " + t.getNombre() + " | DNI: " + t.getDni() + " | Rol: " + t.getClass().getSimpleName());
                }
            }
    
            System.out.print("DNI del trabajador: ");
            String dniTrabajador = sc.nextLine();
            Trabajador trabajador = ctrlPersonas.buscarTrabajadorPorDni(dniTrabajador);
    
            if (trabajador instanceof Mecanico || trabajador instanceof Mantenimiento) {
                trabajador.asignarVehiculo(vehiculo);
    
                for (Incidencia i : incidenciasVehiculos) {
                    if (i.getElementoAfectado().equals(vehiculo)) {
                        i.asignarA(trabajador);
                    }
                }
    
                System.out.println("Vehículo asignado a " + trabajador.getNombre());
            } else {
                System.out.println("El trabajador no es válido para esta asignación.");
            }
    
        } else if (tipoAsignacion.equals("base")) {
            System.out.print("Nombre de la base a asignar: ");
            String nombreBase = sc.nextLine();
            Base base = sistema.buscarBasePorNombre(nombreBase);
    
            if (base == null || !base.isAveriado()) {
                System.out.println("Base no encontrada o no está averiada.");
            }
    
            System.out.println("\n=== Mecánicos disponibles ===");
            for (Trabajador t : ctrlPersonas.obtenerTrabajadores()) {
                if (t instanceof Mecanico) {
                    System.out.println("  - " + t.getNombre() + " | DNI: " + t.getDni());
                }
            }
    
            System.out.print("DNI del mecánico: ");
            String dniMec = sc.nextLine();
            Trabajador trabajador = ctrlPersonas.buscarTrabajadorPorDni(dniMec);
    
            if (trabajador instanceof Mecanico) {
                ((Mecanico) trabajador).asignarBase(base);
    
                for (Incidencia i : incidenciasBases) {
                    if (i.getElementoAfectado().equals(base)) {
                        i.asignarA(trabajador);
                        break;
                    }
                }
    
                System.out.println("Base asignada a " + trabajador.getNombre());
            } else {
                System.out.println("El trabajador no es un mecánico.");
            }
    
        } else {
            System.out.println("Opción no válida. Escriba 'vehiculo' o 'base'.");
        }
    }

    /** Nos permite ver todas las personas registradas en este sistema como usuarios y trabajadores.*/
    private void mostrarPersonasRegistradas() {

        System.out.println("\n===== Usuarios registrados =====\n");
        for (Usuario u : ctrlPersonas.obtenerUsuarios()) {
            System.out.println(u);

        }
        System.out.println("\n===== Trabajadores registrados =====\n");
        for (Trabajador t : ctrlPersonas.obtenerTrabajadores()) {
            System.out.println(t);
        }
    }

    /** Nos permite ver todas los vehículos que han sido utilizados por los usuarios y su coste.*/
    private void mostrarUtilizacionVehiculos() {
        System.out.println("\n===== Utilización de vehículos por usuarios =====");
        Map<Usuario, Map<Vehiculo, Double>> uso = sistema.getCostePorVehiculoYUsuario();
    
        if (uso.isEmpty()) {
            System.out.println("No hay registros de viajes.");
        } else {
            for (Map.Entry<Usuario, Map<Vehiculo, Double>> entrada : uso.entrySet()) {
                Usuario u = entrada.getKey();
                System.out.println("\nUsuario: " + u.getNombre() + " (DNI: " + u.getDni() + ")");
                for (Map.Entry<Vehiculo, Double> detalle : entrada.getValue().entrySet()) {
                    Vehiculo v = detalle.getKey();
                    double costeTotal = detalle.getValue();
                    System.out.println("  - Vehículo: " + v.getIdentificador() + " (" + v.getClass().getSimpleName() + ") -> Coste total: " + String.format("%.2f", costeTotal) + " €");
                }
            }
        }
    }
                    
    /** Nos muestra el uso de los vehiculos en un momento o rango determinado.*/                
    private void mostrarVehiculosEnUso() {
        System.out.println("\n===== Consulta de vehículos en uso por tiempo =====\n");
        System.out.print("¿Desea consultar por (momento/rango)?: ");
        String tipoTiempo = sc.nextLine().toLowerCase();

        LocalDateTime desde, hasta;
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        if (tipoTiempo.equals("momento")) {
            System.out.print("Introduce fecha y hora (yyyy-MM-dd HH:mm): ");
            String input = sc.nextLine();
            desde = LocalDateTime.parse(input, fmt);
            hasta = desde;
        } else if (tipoTiempo.equals("rango")) {
            System.out.print("Fecha y hora de inicio (yyyy-MM-dd HH:mm): ");
            desde = LocalDateTime.parse(sc.nextLine(), fmt);
            System.out.print("Fecha y hora de fin (yyyy-MM-dd HH:mm): ");
            hasta = LocalDateTime.parse(sc.nextLine(), fmt);
        } else {
            System.out.println("Opción no válida.");
            return;
        }

        ArrayList<Vehiculo> enUso = sistema.getVehiculosEnUsoEntre(desde, hasta);
        if (enUso.isEmpty()) {
            System.out.println("No se encontraron vehículos en uso en ese intervalo.");
        } else {
            System.out.println("\nVehículos en uso en ese intervalo:");
            for (Vehiculo v : enUso) {
                System.out.println(" - " + v.getIdentificador() + " (" + v.getClass().getSimpleName() + ")");
            }
        }
    }
    
    /** Nos permite la actualización de la flota de vehículos habilitando la alta, la baja y la modificación de los mismos.*/                
    private void gestionarFlota() {
        System.out.println("\n=== Gestión de la flota de vehículos ===\n");
        System.out.println("1. Alta de vehículo");
        System.out.println("2. Baja de vehículo");
        System.out.println("3. Modificación de vehículo\n");
        System.out.print("Seleccione una opción: ");
        int opcionFlota = sc.nextInt(); sc.nextLine();
    
        switch (opcionFlota) {
            case 1:
                System.out.print("Tipo de vehículo (bicicleta/patinete/motog/motop): ");
                String tipoVeh = sc.nextLine().toLowerCase();
        
                System.out.print("ID del vehículo (bicicleta=BICXXX/patinete=PATXXX/motog=MOTGXX/motop=MOTPXX): ");
                String idNuevo = sc.nextLine().toUpperCase();
        
                if (!validarIDVehiculo(tipoVeh, idNuevo)) {
                    System.out.println("Formato de ID no válido para el tipo de vehículo.");
                    return;
                }
            
                if (sistema.buscarVehiculoPorId(idNuevo) != null) {
                    System.out.println("El ID ya está en uso. Introduzca uno diferente.");
                    return;
                }
            
                System.out.print("Porcentaje de batería: ");
                double bateria = sc.nextDouble(); sc.nextLine();
            
                System.out.print("Ubicación inicial (x y): ");
                int x = sc.nextInt(), y = sc.nextInt(); sc.nextLine();
                Coordenada coord = new Coordenada(x, y);
            
                Vehiculo nuevoVehiculo = null;
            
                if (tipoVeh.equals("bicicleta") || tipoVeh.equals("patinete")) {
                    ArrayList<Base> disponibles = sistema.getBasesDisponibles();
                
                    if (disponibles.isEmpty()) {
                        System.out.println("No hay bases operativas con hueco.");
                        break;
                    }
                
                    System.out.println("\n=== Bases disponibles ===");
                    for (Base b : disponibles) {
                        int libres = b.getCapacidad() - b.getVehiculosAparcados().size();
                        System.out.println(" - " + b.getNombre() +
                                           " | Ubicación: " + b.getUbicacion() +
                                           " | Huecos libres: " + libres);
                    }
                
                    Base sugerida = disponibles.stream()
                            .min(Comparator.comparingDouble(b -> b.getUbicacion().distanciaA(coord)))
                            .orElse(null);
                
                    System.out.println("\nBase sugerida: " + sugerida.getNombre() +
                                       " en " + sugerida.getUbicacion());
                
                    System.out.print("¿Desea usar la base sugerida? (s/n): ");
                    String respuesta = sc.nextLine().toLowerCase();
                
                    Base baseFinal;
                    if (respuesta.equals("s")) {
                        baseFinal = sugerida;
                    } else {
                        System.out.print("Introduzca el nombre de la base deseada: ");
                        String nombreBase = sc.nextLine();
                        baseFinal = sistema.buscarBasePorNombre(nombreBase);
                    
                        if (baseFinal == null || baseFinal.isAveriado() || !baseFinal.hayHueco()) {
                            System.out.println("Base no válida o sin hueco disponible.");
                            break;
                        }
                    }
                
                    if (tipoVeh.equals("bicicleta")) {
                        nuevoVehiculo = new Bicicleta(idNuevo, bateria, coord, baseFinal);
                    } else {
                        nuevoVehiculo = new Patinete(idNuevo, bateria, coord, baseFinal);
                    }
                
                    baseFinal.aparcarVehiculo(nuevoVehiculo);
                
                } else if (tipoVeh.equals("motog")) {
                    nuevoVehiculo = new MotoGrande(idNuevo, bateria, coord);
                } else if (tipoVeh.equals("motop")) {
                    nuevoVehiculo = new MotoPequeña(idNuevo, bateria, coord);
                } else {
                    System.out.println("Tipo no válido.");
                    break;
                }
            
                if (nuevoVehiculo != null) {
                    sistema.registrarVehiculo(nuevoVehiculo);
                    System.out.println("Vehículo registrado correctamente.");
                }
                break;
            
            default:
                System.out.println("Opción inválida.");
        }
    }
    
    /** Nos permite las estadísticas de demanda de las diferentes bases.*/                
    private void mostrarEstadisticasBases() {
        System.out.println("\n===== Estadísticas de uso de bases =====\n");
    
        Map<Base, Integer> mapaDemanda = sistema.estadisticaDemandaBases();
    
        if (mapaDemanda.isEmpty()) {
            System.out.println("No hay datos de demanda aún.");
        }
    
        // Convertir a lista y ordenar por número de viajes (descendente)
        ArrayList<Map.Entry<Base, Integer>> listaOrdenada = new ArrayList<>(mapaDemanda.entrySet());
        listaOrdenada.sort((e1, e2) -> Integer.compare(e2.getValue(), e1.getValue()));
    
        System.out.printf("%-15s %-25s %-20s %-25s%n", "Base", "Ubicación", "Viajes recibidos", "Vehículos actualmente");
        System.out.println("---------------------------------------------------------------------------------------");
    
        for (Map.Entry<Base, Integer> entry : listaOrdenada) {
            Base base = entry.getKey();
            int viajes = entry.getValue();
            int enBase = base.getVehiculosAparcados().size();
            System.out.printf("%-15s %-25s %-20d %-25d%n", base.getNombre(), base.getUbicacion(), viajes, enBase);
        }
    }

    /** Nos muestra los usuarios que deberían ser promocionados a premium por cumplir las condiciones y la promoción de los mismos. */                
    private void promocionarUsuariosPremium() {
        System.out.println("\n===== Promoción de usuarios a Premium =====\n");
                
        ArrayList<Usuario> candidatos = ctrlPersonas.obtenerCandidatosPremium();
    
        if (candidatos.isEmpty()) {
            System.out.println("No hay usuarios candidatos a ser promocionados.");
        } else {
            System.out.println("Usuarios que cumplen condiciones para ser premium:");
            for (Usuario u : candidatos) {
                System.out.print(" - " + u.getNombre() + " (DNI: " + u.getDni() + ")");
    
                ArrayList<String> condiciones = new ArrayList<>();
                if (sistema.cumpleCondicion1(u)) condiciones.add("15 viajes en el último mes");
                if (sistema.cumpleCondicion2(u)) condiciones.add("10 viajes/mes durante 3 meses");
                if (sistema.cumpleCondicion3(u)) condiciones.add("Uso de los 3 tipos de vehículos en 6 meses");
    
                System.out.println(" -> Condiciones cumplidas: " + String.join(", ", condiciones));
            }
    
            System.out.print("¿Desea promocionar a alguno? (s/n): ");
            String promocionar = sc.nextLine().toLowerCase();
    
            if (promocionar.equals("s")) {
                System.out.print("Introduzca el DNI del usuario a promocionar: ");
                String dniPromo = sc.nextLine();
                boolean hecho = ctrlPersonas.promocionarUsuarioAPremium(dniPromo);
                if (hecho) {
                    System.out.println("Usuario promocionado a premium correctamente.");
                } else {
                    System.out.println("No se pudo promocionar (quizás ya es premium o DNI incorrecto).");
                }
            }
        }
    }
}