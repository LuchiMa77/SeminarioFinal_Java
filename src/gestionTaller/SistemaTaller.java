package gestionTaller;

import conexionBD.ConexionBD;
import conexionBD.ClienteDAO;
import conexionBD.RepuestoDAO;

import java.sql.Connection;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaTaller {
    private static List<Cliente> clientes = new ArrayList<>();
    private static List<Mecanico> mecanicos = new ArrayList<>();
    private static List<TipoServicio> servicios = new ArrayList<>();
    private static List<Turno> turnos = new ArrayList<>();

    public static void main(String[] args) {
        inicializarDatos();
        Scanner sc = new Scanner(System.in);
        int opcion;

        try (Connection conn = ConexionBD.getConexion()) {
            if (conn != null) {
                System.out.println("✅ Conexión establecida con la base de datos MySQL.");
            }

            ClienteDAO clienteDAO = new ClienteDAO(conn);
            RepuestoDAO repuestoDAO = new RepuestoDAO(conn);

            do {
                System.out.println("\n=== SISTEMA TALLER MECANICO - LE SIENTO UN RUIDITO ===");
                System.out.println("1. Registrar cliente y vehículo");
                System.out.println("2. Solicitar turno");
                System.out.println("3. Asignar turno a mecánico");
                System.out.println("4. Ver turnos");
                System.out.println("5. Agregar repuesto");
                System.out.println("6. Listar repuestos desde BD");
                System.out.println("7. Generar reporte");
                System.out.println("8. Salir");
                System.out.print("Seleccione una opción: ");
                opcion = sc.nextInt();

                try {
                    switch (opcion) {
                        case 1 -> registrarCliente(sc, clienteDAO);
                        case 2 -> solicitarTurno(sc);
                        case 3 -> asignarTurno(sc);
                        case 4 -> listarTurnos();
                        case 5 -> agregarRepuesto(sc, repuestoDAO);
                        case 6 -> repuestoDAO.listarRepuestos();
                        case 7 -> Reporte.generarReporte(turnos);
                        case 8 -> System.out.println("Saliendo del sistema...");
                        default -> System.out.println("Opción inválida.");
                    }
                } catch (Exception e) {
                    System.out.println("⚠️ Error: " + e.getMessage());
                }

            } while (opcion != 8);

        } catch (Exception e) {
            System.out.println("❌ No se pudo conectar con la base de datos: " + e.getMessage());
        }

        sc.close();
    }

    private static void inicializarDatos() {
        mecanicos.add(new Mecanico(1, "Carlos Gómez", "1234", "Frenos"));
        mecanicos.add(new Mecanico(2, "Luis Pérez", "5678", "Motor"));
        servicios.add(new TipoServicio(1, "Cambio de aceite", 15000));
        servicios.add(new TipoServicio(2, "Frenos", 25000));
    }

    private static void registrarCliente(Scanner sc, ClienteDAO clienteDAO) {
        sc.nextLine();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Teléfono: ");
        String telefono = sc.nextLine();
        Cliente c = new Cliente(clientes.size() + 1, nombre, telefono);

        System.out.print("Patente vehículo: ");
        String patente = sc.nextLine();
        System.out.print("Modelo: ");
        String modelo = sc.nextLine();
        System.out.print("Año: ");
        int anio = sc.nextInt();
        c.agregarVehiculo(new Vehiculo(patente, modelo, anio));
        clientes.add(c);

        try {
            clienteDAO.insertarCliente(c);
            System.out.println("✅ Cliente registrado y guardado en la base de datos.");
        } catch (Exception e) {
            System.out.println("⚠️ Error al guardar el cliente: " + e.getMessage());
        }
    }

    private static void solicitarTurno(Scanner sc) {
        if (clientes.isEmpty()) {
            System.out.println("Debe registrar al menos un cliente.");
            return;
        }
        Cliente cliente = clientes.get(0);
        Vehiculo v = cliente.getVehiculos().get(0);
        TipoServicio servicio = servicios.get(0);
        Turno t = new Turno(turnos.size() + 1, cliente, v, servicio, LocalDate.now());
        turnos.add(t);
        Notificacion.enviar("Nuevo turno registrado para " + cliente.getNombre());
    }

    private static void asignarTurno(Scanner sc) {
        if (turnos.isEmpty()) {
            System.out.println("No hay turnos para asignar.");
            return;
        }
        Turno t = turnos.get(0);
        Mecanico m = mecanicos.get(0);
        t.asignarMecanico(m);
        Notificacion.enviar("Turno asignado al mecánico " + m.getNombre());
    }

    private static void agregarRepuesto(Scanner sc, RepuestoDAO repuestoDAO) {
        sc.nextLine();
        System.out.print("Código del repuesto: ");
        String codigo = sc.nextLine();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Stock actual: ");
        int stockActual = sc.nextInt();
        System.out.print("Stock mínimo: ");
        int stockMinimo = sc.nextInt();

        Repuesto r = new Repuesto(codigo, nombre, stockActual, stockMinimo);

        try {
            repuestoDAO.insertarRepuesto(r);
            System.out.println("✅ Repuesto agregado correctamente a la base de datos.");
        } catch (Exception e) {
            System.out.println("⚠️ Error al agregar el repuesto: " + e.getMessage());
        }
    }

    private static void listarTurnos() {
        if (turnos.isEmpty()) {
            System.out.println("No hay turnos cargados.");
        } else {
            for (Turno t : turnos) {
                t.mostrarTurno();
            }
        }
    }
}
