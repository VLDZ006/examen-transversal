package cl.duoc.examen_final_verona_1.model;

import java.time.LocalDate;

public class Camisa extends Prenda implements Descuento{
    private String tipoCuello;
    private String tipoBoton;

    public Camisa() {
        super();
        this.precio = 20000;
    }

    public Camisa(String codigo, String nombre, String talla,
                  String color, String marca, LocalDate fechaIngreso,
                  String tipoCuello, String tipoBoton) {
        super(codigo, nombre, 20000, talla, color, marca, fechaIngreso, "disponible");
        setTipoCuello(tipoCuello);
        setTipoBoton(tipoBoton);
    }

    public String getTipoCuello() {
        return tipoCuello;
    }

    public void setTipoCuello(String tipoCuello) {
        if (tipoCuello == null || (!tipoCuello.equals("Redondo") && !tipoCuello.equals("En V"))) {
                throw new IllegalArgumentException("Tipo de cuello no válido");
            }
        this.tipoCuello = tipoCuello;
    }

    public String getTipoBoton() {
        return tipoBoton;
    }

    public void setTipoBoton(String tipoBoton) {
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
