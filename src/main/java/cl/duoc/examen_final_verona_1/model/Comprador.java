package cl.duoc.examen_final_verona_1.model;

public class Comprador {
    private int rut;
    private String nombre;
    private String apellido;
    private boolean esSocio;

    public Comprador() {
    }

    public Comprador(int rut, String nombre, String apellido, boolean esSocio) {
        this.rut = rut;
        this.nombre = nombre;
        this.apellido = apellido;
        this.esSocio = esSocio;
    }

    public int getRut() {
        return rut;
    }

    public void setRut(int rut) {
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public boolean isEsSocio() {
        return esSocio;
    }

    public void setEsSocio(boolean esSocio) {
        this.esSocio = esSocio;
    }

    @Override
    public String toString() {
        return super.toString() + "Comprador{" +
                "rut=" + rut +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", esSocio=" + esSocio +
                '}';
    }
}
