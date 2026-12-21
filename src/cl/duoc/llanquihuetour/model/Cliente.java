package cl.duoc.llanquihuetour.model;

public class Cliente extends Persona {
    /**
     * cliente.txt = Datos de los clientes.
     * Un cliente es una Persona ===>>> Herencia
     */

    //ATRIBUTOS CLASE
    private String nacionalidad;


    //CONSTRUCTOR CLASE

    public Cliente(String nombre, Rut rut, int edad, Direccion direccion, String telefono, String email, String nacionalidad) {
        super(nombre, rut, edad, direccion, telefono, email);
        this.nacionalidad = nacionalidad;
    }

    //GETTERS Y SETTERS
    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }


    //TO STRING
    @Override
    public String toString() {
        return "Cliente{" + super.toString() +
                ", nacionalidad='" + nacionalidad + '\'' +
                '}';
    }

    //REGISTRAR
    @Override
    public void registrar() {
        System.out.println("Registrando cliente: " + getNombre());
    }

    //MOSTRAR DATOS
    @Override
    public void mostrarDatos() {
        System.out.println(datosBasicos() + " | " + nacionalidad);
    }
}