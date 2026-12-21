package cl.duoc.llanquihuetour.data;

import cl.duoc.llanquihuetour.interfaces.Registrable;
import cl.duoc.llanquihuetour.model.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Esta clase de Encarga de administrar las colecciones del sistema: agregar, mostrar, buscar y filtrar.
 */
public class GestionReservas {


    private LectorArchivos lector = new LectorArchivos();

    private ArrayList<Cliente> clientes = new ArrayList<>();
    private ArrayList<Guia> guias = new ArrayList<>();
    private ArrayList<ProveedorServicio> proveedores = new ArrayList<>();
    private ArrayList<PaqueteTuristico> paquetes = new ArrayList<>();
    private ArrayList<Reserva> reservas = new ArrayList<>();



    // ---------- CARGA DESDE ARCHIVOS ----------

    /** Lee todos los .txt y llena las colecciones. */
    public void cargarDatos() {
        ArrayList<ActividadTuristica> actividades = lector.cargarActividades();

        clientes = lector.cargarClientes();
        guias = lector.cargarGuias();
        proveedores = lector.cargarProveedores();
        paquetes = lector.cargarPaquetes(guias, actividades);

        for (Reserva r : lector.cargarReservas(clientes, paquetes)) {
            if (!agregarReserva(r)) {
                System.out.println("Reserva omitida (sin cupos): " + r.getCliente().getNombre()
                        + " - " + r.getPaquete().getNombre());
            }
        }
    }


    // ---------- AGREGAR RESERVA ----------

    /** Agrega la reserva solo si el paquete tiene cupos suficientes. Devuelve true si se agregó. */
    public boolean agregarReserva(Reserva reserva) {
        PaqueteTuristico paquete = reserva.getPaquete();
        if (paquete.getCupos() < reserva.getCantidadPersonas()) {
            return false;
        }
        paquete.setCupos(paquete.getCupos() - reserva.getCantidadPersonas());
        reservas.add(reserva);
        return true;
    }


    // ---------- BUSCAR ----------

    /** Busca un paquete por su nombre. Devuelve null si no existe. */
    public PaqueteTuristico buscarPaquete(String nombre) {
        for (PaqueteTuristico p : paquetes) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;
    }


    // ---------- FILTRAR (con sobrecarga) ----------

    /** Devuelve los paquetes de un tipo (lacustre, excursion, cultural o gastronomico). */

    public ArrayList<PaqueteTuristico> filtrarPaquetes(String tipo) {
        ArrayList<PaqueteTuristico> resultado = new ArrayList<>();
        for (PaqueteTuristico p : paquetes) {
            if (p.getTipo().equalsIgnoreCase(tipo)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    /** Devuelve los paquetes cuyo precio no supera el máximo (sobrecarga del metodo anterior). */

    public ArrayList<PaqueteTuristico> filtrarPaquetes(double precioMaximo) {
        ArrayList<PaqueteTuristico> resultado = new ArrayList<>();
        for (PaqueteTuristico p : paquetes) {
            if (p.getPrecio() <= precioMaximo) {
                resultado.add(p);
            }
        }
        return resultado;
    }


    // ---------- LISTA POLIMÓRFICA E INSTANCEOF ----------

    /** Junta las entidades en una sola lista de Registrable. */

    public List<Registrable> obtenerRegistrables() {
        List<Registrable> todos = new ArrayList<>();
        todos.addAll(clientes);
        todos.addAll(guias);
        todos.addAll(proveedores);
        todos.addAll(paquetes);
        todos.addAll(reservas);
        return todos;
    }

    /** Recorre la lista polimórfica y muestra cada elemento según su tipo. */

    public void mostrarTodo() {
        for (Registrable r : obtenerRegistrables()) {
            if (r instanceof Cliente) {
                System.out.print("[CLIENTE] ");
            } else if (r instanceof Guia) {
                System.out.print("[GUÍA] ");
            } else if (r instanceof ProveedorServicio) {
                System.out.print("[PROVEEDOR] ");
            } else if (r instanceof PaqueteTuristico) {
                System.out.print("[PAQUETE] ");
            } else if (r instanceof Reserva) {
                System.out.print("[RESERVA] ");
            }
            r.mostrarDatos();
        }
    }


    // ---------- GETTERS ----------

    public ArrayList<Cliente> getClientes() { return clientes; }
    public ArrayList<Guia> getGuias() { return guias; }
    public ArrayList<ProveedorServicio> getProveedores() { return proveedores; }
    public ArrayList<PaqueteTuristico> getPaquetes() { return paquetes; }
    public ArrayList<Reserva> getReservas() { return reservas; }
}