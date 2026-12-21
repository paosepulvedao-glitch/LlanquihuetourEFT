package cl.duoc.llanquihuetour.ui;

import cl.duoc.llanquihuetour.data.GestionReservas;
import cl.duoc.llanquihuetour.interfaces.Registrable;
import cl.duoc.llanquihuetour.model.Cliente;
import cl.duoc.llanquihuetour.model.PaqueteTuristico;
import cl.duoc.llanquihuetour.model.Reserva;

import java.util.List;
import java.util.Scanner;

/**
 * Menú por consola con Scanner del sistema de gestión de Llanquihue Tour. Debido a que mostrar la información en
 * pantalla era demasiado extensa, decidí crear un menu con opciones que mostrara solamente lo que
 * nosotros seleccionemos
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final GestionReservas gestion = new GestionReservas();

    public static void main(String[] args) {
        gestion.cargarDatos();

        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Elige una opción: ");
            ejecutarOpcion(opcion);
        } while (opcion != 0);

        System.out.println("Hasta luego.");
    }

    private static void mostrarMenu() {
        System.out.println("\n===== LLANQUIHUE TOUR =====");
        System.out.println("1. Ver clientes");
        System.out.println("2. Ver guías");
        System.out.println("3. Ver proveedores");
        System.out.println("4. Ver paquetes turísticos");
        System.out.println("5. Ver reservas");
        System.out.println("6. Buscar paquete por nombre");
        System.out.println("7. Filtrar paquetes");
        System.out.println("8. Crear reserva");
        System.out.println("9. Ver todo (lista polimórfica)");
        System.out.println("0. Salir");
    }

    private static void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1 -> listar("CLIENTES", gestion.getClientes());
            case 2 -> listar("GUÍAS", gestion.getGuias());
            case 3 -> listar("PROVEEDORES", gestion.getProveedores());
            case 4 -> listar("PAQUETES", gestion.getPaquetes());
            case 5 -> listar("RESERVAS", gestion.getReservas());
            case 6 -> buscarPaquete();
            case 7 -> filtrarPaquetes();
            case 8 -> crearReserva();
            case 9 -> gestion.mostrarTodo();
            case 0 -> { }
            default -> System.out.println("Opción no válida.");
        }
    }


    // ---------- OPERACIONES ----------

    private static void buscarPaquete() {
        System.out.print("Nombre del paquete: ");
        PaqueteTuristico p = gestion.buscarPaquete(scanner.nextLine().trim());
        if (p == null) {
            System.out.println("No existe ese paquete.");
        } else {
            p.mostrarDatos();
        }
    }

    private static void filtrarPaquetes() {
        System.out.println("1. Por tipo (lacustre, excursion, cultural, gastronomico)");
        System.out.println("2. Por precio máximo");
        int tipoFiltro = leerEntero("Elige: ");

        if (tipoFiltro == 1) {
            System.out.print("Tipo: ");
            listar("PAQUETES FILTRADOS", gestion.filtrarPaquetes(scanner.nextLine().trim()));
        } else if (tipoFiltro == 2) {
            double maximo = leerEntero("Precio máximo: ");
            listar("PAQUETES FILTRADOS", gestion.filtrarPaquetes(maximo));
        } else {
            System.out.println("Opción no válida.");
        }
    }

    private static void crearReserva() {
        listar("CLIENTES", gestion.getClientes());
        int numCliente = leerEntero("Número del cliente: ");
        listar("PAQUETES", gestion.getPaquetes());
        int numPaquete = leerEntero("Número del paquete: ");

        if (numCliente < 1 || numCliente > gestion.getClientes().size()
                || numPaquete < 1 || numPaquete > gestion.getPaquetes().size()) {
            System.out.println("Opción no valida.");
            return;
        }

        int personas = leerEntero("Cantidad de personas: ");
        if (personas < 1) {
            System.out.println("La cantidad debe ser al menos 1.");
            return;
        }
        System.out.print("Fecha (dd-mm-aaaa): ");
        String fecha = scanner.nextLine().trim();

        Cliente cliente = gestion.getClientes().get(numCliente - 1);
        PaqueteTuristico paquete = gestion.getPaquetes().get(numPaquete - 1);
        Reserva reserva = new Reserva(cliente, paquete, fecha, personas);

        if (gestion.agregarReserva(reserva)) {
            System.out.println("Reserva creada. Total a pagar: $" + reserva.getPrecioTotal());
        } else {
            System.out.println("No hay cupos suficientes en " + paquete.getNombre() + ".");
        }
    }


    // ---------- AUXILIARES ----------

    /** Muestra una lista numerada, usando mostrarDatos() de cada elemento. */

    private static void listar(String titulo, List<? extends Registrable> lista) {
        System.out.println("\n--- " + titulo + " ---");
        int numero = 1;
        for (Registrable r : lista) {
            System.out.print(numero + ". ");
            r.mostrarDatos();
            numero++;
        }
    }

    /** Lee un número entero; si el usuario escribe otra cosa, devuelve -1. */

    private static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}