package cl.duoc.llanquihuetour.model;

public class ProveedorServicio extends Persona{

    /**
     * Un Proveedor es una Persona ===>>> Herencia
     */

    //ATRIBUTOS CLASE
    private String nombreEmpresa;
    private String tipoServicio;               //Transporte o Alojamiento
    private double tarifa;


    //CONSTRUCTOR CLASE
    public ProveedorServicio(String nombre, Rut rut, int edad, Direccion direccion, String telefono, String email, String nombreEmpresa, String tipoServicio, double tarifa) {
        super(nombre, rut, edad, direccion, telefono, email);
        this.nombreEmpresa = nombreEmpresa;
        this.tipoServicio = tipoServicio;
        this.tarifa = tarifa;
    }


    //GETTERS Y SETTERS
    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public double getTarifa() {
        return tarifa;
    }

    public void setTarifa(double tarifa) {
        this.tarifa = tarifa;
    }


    //TO STRING
    @Override
    public String toString() {
        return "ProveedorServicio{" + super.toString() +
                ", nombreEmpresa='" + nombreEmpresa + '\'' +
                ", tipoServicio='" + tipoServicio + '\'' +
                ", tarifa=" + tarifa +
                '}';
    }

    //REGISTRAR
    @Override
    public void registrar() {
        System.out.println("Registrando proveedor: " + nombreEmpresa + " (" + getNombre() + ")");
    }

    //MOSTRAR DATOS
    @Override
    public void mostrarDatos() {
        System.out.println(datosBasicos() + " | " + nombreEmpresa + " | " + tipoServicio + " | $" + tarifa);
    }
}



