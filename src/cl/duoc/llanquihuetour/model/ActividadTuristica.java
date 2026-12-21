package cl.duoc.llanquihuetour.model;

public class ActividadTuristica {

    //ATRIBUTOS CLASE
    private String nombre;
    private String tipo;                           //Excursion, Gastronomico, Lacustre o Cultural

    //CONSTRUCTOR CLASE
    public ActividadTuristica(String nombre, String tipo) {
        this.nombre = nombre;
        this.tipo = tipo;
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

    @Override
    public String toString() {
        return "ActividadTuristica{" +
                "nombre='" + nombre + '\'' +
                ", tipo='" + tipo + '\'' +
                '}';
    }
}