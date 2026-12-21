package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.interfaces.Registrable;

import java.util.ArrayList;

public class PaqueteTuristico implements Registrable {

    /**
     * paqueteTuristico.txt = Datos y precio del paquete
     * La clase PaqueteTuristico contiene las clases de Guia y ActividadTuristica ===>>> Composicion
     */

    //ATRIBUTOS CLASE
    private String nombre;
    private String tipo;                         //Excursion,Gastronomico,Lacustre o Cultural
    private double precio;
    private int duracionHoras;
    private int cupos;
    private Guia guia;
    private ArrayList<ActividadTuristica> actividades;


    //CONSTRUCTOR CLASE
    public PaqueteTuristico(String nombre, String tipo, double precio, int duracionHoras, int cupos, Guia guia) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.precio = precio;
        this.duracionHoras = duracionHoras;
        this.cupos = cupos;
        this.guia = guia;
        this.actividades = new ArrayList<>();
    }


    /**
     * Necesitamos esto para agregar actividades
     */
    public void agregarActividad(ActividadTuristica actividad) {
        actividades.add(actividad);
    }


    //GETTERS Y SETTERS
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(int duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    public int getCupos() {
        return cupos;
    }

    public void setCupos(int cupos) {
        this.cupos = cupos;
    }

    public Guia getGuia() {
        return guia;
    }

    public void setGuia(Guia guia) {
        this.guia = guia;
    }

    public ArrayList<ActividadTuristica> getActividades() {
        return actividades;
    }


    //TO STRING
    @Override
    public String toString() {
        return "PaqueteTuristico{" +
                "nombre='" + nombre + '\'' +
                ", tipo='" + tipo + '\'' +
                ", precio=" + precio +
                ", duracionHoras=" + duracionHoras +
                ", cupos=" + cupos +
                ", guia=" + guia.getNombre() +
                ", actividades=" + actividades +
                '}';
    }

    //REGISTRAR
    @Override
    public void registrar() {
        System.out.println("Registrando paquete: " + nombre);
    }

    //MOSTRAR DATOS
    @Override
    public void mostrarDatos() {
        System.out.println(nombre + " | " + tipo + " | $" + precio + " | " + duracionHoras + " h | " +
                cupos + " cupos | Guía: " + guia.getNombre() + " | " + actividades.size() + " actividad(es)");
    }
}