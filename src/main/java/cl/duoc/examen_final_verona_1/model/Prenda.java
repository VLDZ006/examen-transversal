package cl.duoc.examen_final_verona_1.model;

import java.util.Date;

public abstract class Prenda {
    protected String codigo;
    protected String nombre;
    protected double precio;
    protected String color;
    protected String marca;
    protected Date fechaIngreso;
    protected String estado;

    public Prenda() {
    }

    public Prenda(String codigo, String nombre, double precio, String color, String marca, Date fechaIngreso, String estado) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.color = color;
        this.marca = marca;
        this.fechaIngreso = fechaIngreso;
        this.estado = estado;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(Date fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Prenda{" +
                "codigo='" + codigo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", color='" + color + '\'' +
                ", marca='" + marca + '\'' +
                ", fechaIngreso=" + fechaIngreso +
                ", estado='" + estado + '\'' +
                '}';
    }

    public abstract double calcularPrecioFinal();
}
