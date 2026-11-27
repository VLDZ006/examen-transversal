package cl.duoc.examen_final_verona_1.model;

import java.time.LocalDate;

public class Polera extends Prenda{
    private String tipoManga;
    private String material;

    public Polera() {
    }

    public Polera(String codigo, String nombre, double precio, String color, String marca, LocalDate fechaIngreso, String estado, String tipoManga, String material) {
        super(codigo, nombre, precio, color, marca, fechaIngreso, estado);
        setTipoManga(tipoManga);
        setMaterial(material);
    }

    public String getTipoManga() {
        return tipoManga;
    }

    public void setTipoManga(String tipoManga) {
        if (tipoManga == null || (!tipoManga.equals("Larga") && !tipoManga.equals("Corta"))) {
            throw new IllegalArgumentException("Tipo de manga no válido");
        }
        this.tipoManga = tipoManga;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        if (material == null || (!material.equals("Algodón") && !material.equals("Poliéster"))) {
            throw new IllegalArgumentException("Tipo de material no válido");
        }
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
