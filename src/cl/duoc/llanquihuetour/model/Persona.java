package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.interfaces.Registrable;

/**
 * La clase persona contiene las clases de Rut y Direccion ===>>> Composicion
 */

public class Persona implements Registrable {

    private String nombre;
    private Rut rut;
    private int edad;
    private Direccion direccion;
    private String telefono;
    private String email;


    //CONSTRUCTOR CLASE
    public Persona(String nombre, Rut rut, int edad, Direccion direccion, String telefono, String email) {
        this.nombre = nombre;
        this.rut = rut;
        this.edad = edad;
        this.direccion = direccion;
        this.telefono = telefono;
        this.email = email;
    }


    // ---------------- AUXILIAR ----------------
    /** Datos básicos en una línea; las subclases lo reutilizan. Esto es para compactar informacion
     */

    protected String datosBasicos() {
        return nombre + " | " + rut + " | " + edad + " años | " + direccion.getCiudad() +
                " | " + telefono + " | " + email;
    }


    //GETTERS Y SETTERS
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Rut getRut() {
        return rut;
    }

    public void setRut(Rut rut) {
        this.rut = rut;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


    //TO STRING
    @Override
    public String toString() {
        return "Persona{" +
                "nombre='" + nombre + '\'' +
                ", rut=" + rut +
                ", edad=" + edad +
                ", direccion=" + direccion +
                ", telefono='" + telefono + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    //REGISTRAR
    @Override
    public void registrar() {
        System.out.println("Registrando persona: " + nombre + " (" + rut + ")");
    }

    //MOSTRAR DATOS
    @Override
    public void mostrarDatos() {
        System.out.println(datosBasicos());
    }
}