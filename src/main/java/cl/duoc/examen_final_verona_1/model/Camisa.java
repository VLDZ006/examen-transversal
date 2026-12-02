package cl.duoc.examen_final_verona_1.model;

import java.time.LocalDate;

public class Camisa extends Prenda implements Descuento{
    private String tipoCuello;
    private String tipoBoton;

    public Camisa() {
        super();
    }

    public Camisa(String codigo, String nombre, double precio, String talla,
                  String color, String marca, LocalDate fechaIngreso,
                  String tipoCuello, String tipoBoton) {
        super(codigo, nombre, precio, talla, color, marca, fechaIngreso);
        setTipoCuello(tipoCuello);
        setTipoBoton(tipoBoton);
    }

    public String getTipoCuello() {
        return tipoCuello;
    }

    public void setTipoCuello(String tipoCuello) {
        validarEdicion();
        if (tipoCuello == null || (!tipoCuello.equals("Redondo") && !tipoCuello.equals("En V"))) {
                throw new IllegalArgumentException("Tipo de cuello no válido");
            }
        this.tipoCuello = tipoCuello;
    }

    public String getTipoBoton() {
        return tipoBoton;
    }

    public void setTipoBoton(String tipoBoton) {
        validarEdicion();
        if (tipoBoton == null || (!tipoBoton.equals("Chico") && !tipoBoton.equals("Grande"))) {
            throw new IllegalArgumentException("Tipo de botón no válido");
        }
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
        return getPrecio() - calcularDescuento();
    }

    @Override
    public double calcularDescuento() {
        if(getComprador() != null && getComprador().isEsSocio()){
            return getPrecio() * 0.22;
        }else{
            return getPrecio() * 0.10;
        }
    }
}
