package cl.duoc.examen_final_verona_1.model;

import java.time.LocalDate;

public class Polera extends Prenda implements Descuento{
    private String tipoManga;
    private String material;

    public Polera() {
        super();
    }

    public Polera(String codigo, String nombre,double precio, String talla,
                  String color, String marca, LocalDate fechaIngreso,
                  String tipoManga, String material) {
        super(codigo, nombre, precio,talla, color, marca, fechaIngreso);
        setTipoManga(tipoManga);
        setMaterial(material);
    }

    public String getTipoManga() {
        return tipoManga;
    }

    public void setTipoManga(String tipoManga) {
        validarEdicion();
        if (tipoManga == null || (!tipoManga.equals("Larga") && !tipoManga.equals("Corta"))) {
            throw new IllegalArgumentException("Tipo de manga no válido");
        }
        this.tipoManga = tipoManga;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        validarEdicion();
        if (material == null || (!material.equals("Algodón") && !material.equals("Poliéster"))) {
            throw new IllegalArgumentException("Tipo de material no válido");
        }
        this.material =  material;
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
        return getPrecio() - calcularDescuento();
    }

    @Override
    public double calcularDescuento() {
        return getPrecio()*0;
    }
}
