package cl.duoc.examen_final_verona_1.model;

import java.time.LocalDate;

public class Camisa extends Prenda{
    private String tipoCuello;
    private String tipoBoton;

    public Camisa() {
    }

    public Camisa(String codigo, String nombre, double precio, String color, String marca, LocalDate fechaIngreso, String estado, String tipoCuello, String tipoBoton) {
        super(codigo, nombre, precio, color, marca, fechaIngreso, estado);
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
        return 0;
    }
}
