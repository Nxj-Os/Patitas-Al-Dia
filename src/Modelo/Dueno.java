package Modelo;

public class Dueno extends Persona {
    private String codigoTutor;
    private String direccion;

    public Dueno(String dni, String nombre, String telefono, String correo, String direccion) {
        super(dni, nombre, telefono, correo);
        this.codigoTutor = "T-" + dni;
        this.direccion = direccion;
    }

    public String getCodigoTutor() { return codigoTutor; }
    public String getDireccion() { return direccion; }

    public void setDireccion(String direccion) { this.direccion = direccion; }
}
