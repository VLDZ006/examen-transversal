package cl.duoc.examen_final_verona_1.model;

import java.util.Date;

public class Polera extends Prenda{
    private String tipoManga;
    private String material;

    public Polera() {
    }

    public Polera(String codigo, String nombre, double precio, String color, String marca, Date fechaIngreso, String estado, String tipoManga, String material) {
        super(codigo, nombre, precio, color, marca, fechaIngreso, estado);
        this.tipoManga = tipoManga;
        this.material = material;
    }

    public String getTipoManga() {
        return tipoManga;
    }

    public void setTipoManga(String tipoManga) {
        this.tipoManga = tipoManga;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    @Override
    public String toString() {
        return super.toString() + "Polera{" +
                "tipoManga='" + tipoManga + '\'' +
                ", material='" + material + '\'' +
                '}';
    }

    @Override
    public double calcularPrecioFinal() {
        return 0;
    }
}
