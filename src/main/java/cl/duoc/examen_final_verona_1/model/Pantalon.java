package cl.duoc.examen_final_verona_1.model;

import java.time.LocalDate;
import java.util.Date;

public class Pantalon extends Prenda {
    private String tipoCorte;
    private String tipoTela;

    public Pantalon() {
    }

    public Pantalon(String codigo, String nombre, double precio, String color, String marca, LocalDate fechaIngreso, String estado, String tipoCorte, String tipoTela) {
        super(codigo, nombre, precio, color, marca, fechaIngreso, estado);
        setTipoCorte(tipoCorte);
        setTipoTela(tipoTela);
    }

    public String getTipoCorte() {
        return tipoCorte;
    }

    public void setTipoCorte(String tipoCorte) {
        if (tipoCorte == null || (!tipoCorte.equals("Recto") && !tipoCorte.equals("Ancho"))) {
            throw new IllegalArgumentException("Tipo de corte no válido");
        }
        this.tipoCorte = tipoCorte;
    }

    public String getTipoTela() {
        return tipoTela;
    }

    public void setTipoTela(String tipoTela) {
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
        return 0;
    }

}


