package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.interfaces.Registrable;

public class Reserva implements Registrable {

    /**
     * Reserva.txt = Qué cliente reservó qué, cuándo y para cuántos
     * La clase Reserva contiene las clases de Cliente y PaqueteTuristico ===>>> Composicion
     */

    //ATRIBUTOS CLASE
    private Cliente cliente;
    private PaqueteTuristico paquete;
    private String fechaReserva;
    private int cantidadPersonas;
    private double precioTotal;

    //CONSTRUCTOR CLASE
    public Reserva(Cliente cliente, PaqueteTuristico paquete, String fechaReserva, int cantidadPersonas) {
        this.cliente = cliente;
        this.paquete = paquete;
        this.fechaReserva = fechaReserva;
        this.cantidadPersonas = cantidadPersonas;
        this.precioTotal = paquete.getPrecio() * cantidadPersonas;
    }

    //GETTERS Y SETTERS
    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public PaqueteTuristico getPaquete() {
        return paquete;
    }

    public void setPaquete(PaqueteTuristico paquete) {
        this.paquete = paquete;
        this.precioTotal = paquete.getPrecio() * cantidadPersonas;
    }

    public String getFechaReserva() {
        return fechaReserva;
    }

    public void setFechaReserva(String fechaReserva) {
        this.fechaReserva = fechaReserva;
    }

    public int getCantidadPersonas() {
        return cantidadPersonas;
    }

    public void setCantidadPersonas(int cantidadPersonas) {
        this.cantidadPersonas = cantidadPersonas;
        this.precioTotal = paquete.getPrecio() * cantidadPersonas;
    }

    public double getPrecioTotal() {
        return precioTotal;
    }


    //TO STRING
    @Override
    public String toString() {
        return "Reserva{" +
                "cliente=" + cliente.getNombre() +
                ", paquete=" + paquete.getNombre() +
                ", fechaReserva='" + fechaReserva + '\'' +
                ", cantidadPersonas=" + cantidadPersonas +
                ", precioTotal=" + precioTotal +
                '}';
    }

    //REGISTRAR
    @Override
    public void registrar() {
        System.out.println("Registrando reserva de " + cliente.getNombre());
    }

    //MOSTRAR DATOS
    @Override
    public void mostrarDatos() {
        System.out.println("Reserva: " + cliente.getNombre() + " | " + paquete.getNombre() +
                " | " + fechaReserva + " | " + cantidadPersonas + " personas | Total: " + precioTotal);
    }
}