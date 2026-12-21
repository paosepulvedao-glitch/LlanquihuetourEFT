package cl.duoc.llanquihuetour.model;

public class Guia extends Persona {

    /**
     * Un guia es una Persona ===>>> Herencia
     */

    //ATRIBUTOS CLASE
    private String idioma;              //Español, Ingles, Portugues, Chino, Ruso, Frances, Aleman
    private String especialidad;


    //CONSTRUCTOR CLASE
    public Guia(String nombre, Rut rut, int edad, Direccion direccion, String telefono, String email, String idioma, String especialidad) {
        super(nombre, rut, edad, direccion, telefono, email);
        this.idioma = idioma;
        this.especialidad = especialidad;
    }

    //GETTERS Y SETTERS
    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }


    //TO STRING
    @Override
    public String toString() {
        return "Guia{" + super.toString() +
                ", idioma='" + idioma + '\'' +
                ", especialidad='" + especialidad + '\'' +
                '}';
    }

    //REGISTRAR
    @Override
    public void registrar() {
        System.out.println("Registrando guía: " + getNombre());
    }

    //MOSTRAR DATOS
    @Override
    public void mostrarDatos() {
        System.out.println(datosBasicos() + " | " + idioma + " | " + especialidad);
    }
}
