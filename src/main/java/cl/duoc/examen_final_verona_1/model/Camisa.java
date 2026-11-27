package cl.duoc.examen_final_verona_1.model;

import java.util.Date;

public class Camisa extends Prenda{
    private String tipoCuello;
    private String tipoBoton;

    public Camisa() {
    }

    public Camisa(String codigo, String nombre, double precio, String color, String marca, Date fechaIngreso, String estado, String tipoCuello, String tipoBoton) {
        super(codigo, nombre, precio, color, marca, fechaIngreso, estado);
        this.tipoCuello = tipoCuello;
        this.tipoBoton = tipoBoton;
    }

    public String getTipoCuello() {
        return tipoCuello;
    }

    public void setTipoCuello(String tipoCuello) {
        this.tipoCuello = tipoCuello;
    }

    public String getTipoBoton() {
        return tipoBoton;
    }

    public void setTipoBoton(String tipoBoton) {
        this.tipoBoton = tipoBoton;
    }

    @Override
    public String toString() {
        return super.toString() + "Camisa{" +
                "tipoCuello='" + tipoCuello + '\'' +
                ", tipoBoton='" + tipoBoton + '\'' +
                '}';
    }

    @Override
    public double calcularPrecioFinal() {
        return 0;
    }
}
