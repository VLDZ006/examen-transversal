package cl.duoc.examen_final_verona_1.model;

import java.time.LocalDate;
import java.util.Date;

public class Pantalon extends Prenda implements Descuento{
    private String tipoCorte;
    private String tipoTela;

    public Pantalon() {
        super();
    }

    public Pantalon(String codigo, String nombre, double precio, String talla,
                    String color, String marca, LocalDate fechaIngreso,
                    String tipoCorte, String tipoTela) {
        super(codigo, nombre, precio, talla, color, marca, fechaIngreso);
        setTipoCorte(tipoCorte);
        setTipoTela(tipoTela);
    }

    public String getTipoCorte() {
        return tipoCorte;
    }

    public void setTipoCorte(String tipoCorte) {
        validarEdicion();
        if (tipoCorte == null || (!tipoCorte.equals("Recto") && !tipoCorte.equals("Ancho"))) {
            throw new IllegalArgumentException("Tipo de corte no válido");
        }
        this.tipoCorte = tipoCorte;
    }

    public String getTipoTela() {
        return tipoTela;
    }

    public void setTipoTela(String tipoTela) {
        validarEdicion();
        if (tipoTela == null || (!tipoTela.equals("Algodón") && !tipoTela.equals("Mezclilla"))) {
            throw new IllegalArgumentException("Tipo de tela no válido");
        }
        this.tipoTela = tipoTela;
    }

    @Override
    public String toString() {
        return super.toString() + "Pantalon{" +
                "tipoCorte='" + tipoCorte + '\'' +
                ", tipoTela='" + tipoTela + '\'' +
                '}';
    }

    @Override
    public double calcularPrecioFinal() {
        return getPrecio() - calcularDescuento();
    }

    @Override
    public double calcularDescuento() {
        return getPrecio() * 0.05;
    }
}


