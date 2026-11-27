package cl.duoc.examen_final_verona_1.model;

import java.util.Date;

public class Pantalon extends Prenda {
    private String tipoCorte;
    private String tipoTela;

    public Pantalon() {
    }

    public Pantalon(String codigo, String nombre, double precio, String color, String marca, Date fechaIngreso, String estado, String tipoCorte, String tipoTela) {
        super(codigo, nombre, precio, color, marca, fechaIngreso, estado);
        this.tipoCorte = tipoCorte;
        this.tipoTela = tipoTela;
    }

    public String getTipoCorte() {
        return tipoCorte;
    }

    public void setTipoCorte(String tipoCorte) {
        this.tipoCorte = tipoCorte;
    }

    public String getTipoTela() {
        return tipoTela;
    }

    public void setTipoTela(String tipoTela) {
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
        return 0;
    }

}


